/**
 * A class representing the utility methods necessary to opportunely manage the drawing of sprites and the update of
 * characters'coordinates.
 * @author Lorenzo Massone
 * @author Luca Tonelli
 * @version 1.1
 */
package controller;

import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import model.Character;
import model.Floor;
import model.MediaSound;
import model.Pair;
import model.MediaSound.Sounds;

public class Settings {
    private CharacterView view;
    private final Floor floor;
    private boolean runGame = true;

    public static enum MoveSet {
        Light, Strong, Walk, Idle, Jump, Dead
    }

    public Settings(CharacterView view, Floor floor) {
        this.view = view;
        this.floor = floor;
    }

    public final static int COLLISION_BOUNDS = 125;

    private int lightAtkIndex = 0;
    private int strongAtkIndex = 0;
    private boolean stopLightAtk = true;
    private boolean stopStrongAtk = true;

    Service<Void> waitLightAtkTime = new Service<Void>() {
        @Override
        protected Task<Void> createTask() {
            return new Task<Void>() {
                protected Void call() throws Exception {
                    stopLightAtk = false;
                    try {
                        // la sleep va dentro il try
                        Thread.sleep(40);
                    } catch (InterruptedException interrupted) {
                        if (isCancelled()) {
                            // per permettere che questo Thread venga rilanciato eventualmente
                            stopLightAtk = true;
                            updateMessage("Cancelled");
                        }
                    }
                    stopLightAtk = true;
                    return null;
                }
            };
        }
    };

    Service<Void> waitStrongAtkTime = new Service<Void>() {
        @Override
        protected Task<Void> createTask() {
            return new Task<Void>() {
                protected Void call() throws Exception {
                    stopStrongAtk = false;
                    try {
                        // la sleep va dentro il try
                        Thread.sleep(40);

                    } catch (InterruptedException interrupted) {
                        if (isCancelled()) {
                            // per permettere che questo Thread venga rilanciato eventualmente
                            stopStrongAtk = true;
                            updateMessage("Cancelled");
                        }
                    }
                    stopStrongAtk = true;
                    return null;
                }
            };
        }
    };

    /**
     * Updates the current position of the characters based on current speed and on
     * elapsed time.
     * 
     * @param c1,
     *                           c2 are the players which position has to be updated
     * @param elapsedSeconds
     *                           since the previous call of the method
     */
    public void updateCharacterPosition(final Character c1, final Character c2, double elapsedSeconds) {
        int horiz = 0;
        int vert = 0;

        if (c1.getX() == c2.getX() && c1.getY() == c2.getY() && c1.getX() == 0) {
            c2.setX(c2.getX() + c2.getImageWidth() - Settings.COLLISION_BOUNDS);
        }
        if (c1.getX() == c2.getX() && c1.getY() == c2.getY() && c1.getX() == this.floor.getWidth() - (c1.getImageWidth() / 1.5)) {
            c2.setX(c2.getX() - c2.getImageWidth() + Settings.COLLISION_BOUNDS);
        }

        if (c1.isLeft() && this.collisionsControlerLeft(c1, c2))
            horiz = horiz - 3;

        if (c1.isRight() && this.collisionsControlerRight(c1, c2))
            horiz = horiz + 3;

        c1.setX(this.clamp(c1.getX() + horiz * c1.getSpeed() * elapsedSeconds, 0,
                this.floor.getWidth() - (c1.getImageWidth() / 1.5)));

        if (c1.isUp() && !c1.getJumpStatement()) {
            MediaSound.Sounds.JUMP.playSound(Sounds.JUMP);
            c1.setJumpStatement(true);
        }

        if (c1.getJumpStatement()) {
            vert -= c1.getJumpSpeed();// Move the player on the y-axis based on the strength of the jump.
            c1.setJumpSpeed(c1.getJumpSpeed() - 0.35);
        }
        if (c1.getY() >= Floor.FLOOR_LINE - c1.getImageHeight()) {
            c1.setJumpSpeed(c1.getDef_speed_jump());
            c1.setJumpStatement(false);
            c1.setY(Floor.FLOOR_LINE - c1.getImageHeight());
        }

        if (!c1.isUp() && !c1.getJumpStatement() && c1.getY() <= Floor.FLOOR_LINE - c1.getImageHeight())
            c1.setY(Floor.FLOOR_LINE - c1.getImageHeight());

        c1.setY(this.clamp(c1.getY() + vert * c1.getSpeed() * elapsedSeconds, 0, Floor.FLOOR_LINE - c1.getImageHeight()));

        if (c1.getBar().isDead()) {
            MediaSound.Sounds.DEATH.playSound(Sounds.DEATH);
            this.runGame = false;
        }

    }

    /**
     * A method to draw the right frame according to the current action the player
     * is doing.
     * 
     * @param elapsedSeconds
     *                           seconds passed from last main cycle
     * @param player
     *                           that will be drawn
     */
    public void drawPlayer(double elapsedSeconds, Character player) throws FileNotFoundException {
        List<Double> li = new LinkedList<>();
        double x = player.getX();
        double y = player.getY();
        Optional<Integer> index = Optional.of(0);
        MoveSet value = MoveSet.Idle;
        if (player.getBar().isDead()) {
            value = MoveSet.Dead;
        } else if (player.isLightAttacking()) {
            index = Optional.of(lightAtkIndex);
            value = MoveSet.Light;
            if (this.stopLightAtk) {
                this.lightAtkIndex++;
                this.waitLightAtkTime.restart();
            }
            if (this.lightAtkIndex >= view.getAnimationSize(MoveSet.Light)) {
                this.lightAtkIndex = 0;
                player.setLightAttacking(false);
                value = MoveSet.Idle;
            }
        } else if (player.isStrongAttacking()) {
            index = Optional.of(strongAtkIndex);
            value = MoveSet.Strong;
            if (this.stopStrongAtk) {
                this.strongAtkIndex++;
                this.waitStrongAtkTime.restart();
            }
            if (this.strongAtkIndex >= view.getAnimationSize(MoveSet.Strong)) {
                this.strongAtkIndex = 0;
                player.setStrongAttacking(false);
                value = MoveSet.Idle;
            }
        } else if (player.isUp()) {
            value = MoveSet.Jump;
        } else if ((player.isRight() || player.isLeft()) && !player.getJumpStatement()) {
            value = MoveSet.Walk;
        } else {
            value = MoveSet.Idle;
        }
        li = view.update(value, new Pair<Double, Double>(x, y), player.isOrientation(), elapsedSeconds, index);
        player.setImageHeight(li.get(0));
        player.setImageWidth(li.get(1));

    }

    public boolean collisionsControlerRight(final Character c1, final Character c2) {
        if (this.determinateFirstCharacterPosition(c1.getX(), c2.getX())) {
            if (c1.getX() + c1.getImageWidth() - Settings.COLLISION_BOUNDS > c2.getX() && c1.isRight()
                    && this.collisionsControlerJump(c1, c2) && this.collisionsControlerUnder(c1, c2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean collisionsControlerLeft(final Character c1, final Character c2) {
        if (this.determinateFirstCharacterPosition(c2.getX(), c1.getX())) {
            if (c1.getX() + Settings.COLLISION_BOUNDS < c2.getX() + c2.getImageWidth() && c1.isLeft()
                    && this.collisionsControlerJump(c1, c2) && this.collisionsControlerUnder(c1, c2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean collisionsControlerJump(final Character c1, final Character c2) {

        if (c1.getY() - Settings.COLLISION_BOUNDS - 50 + c1.getImageHeight() < c2.getY() && c1.getJumpStatement()) {
            return false;

        }
        return true;

    }

    public boolean collisionsControlerUnder(final Character c1, final Character c2) {

        if (c2.getY() - Settings.COLLISION_BOUNDS + c1.getImageHeight() < c1.getY() && c2.getJumpStatement()) {
            return false;

        }
        return true;

    }

    public boolean determinateFirstCharacterPosition(final double x1, final double x2) {
        return (x1 > x2) ? false : true;
    }

    /**
     * A method that returns the current coordinate ( x or y ) of the character if
     * it's between the edges of the Background, otherwise the minimum or max
     * position allowed.
     * 
     * @param value
     *                     is the current coordinate that is "clamped"
     * @param minValue
     *                     is the minimum value allowed
     * @param maxValue
     *                     is the maximum value allowed
     * @return
     */
    public double clamp(double value, double minValue, double maxValue) {
        if (value < minValue)
            return minValue;
        if (value > maxValue)
            return maxValue;
        return value;
    }

    /**
     * A method to check if the game is running
     * 
     * @return true if it's running, false otherwise
     */
    public boolean isRunGame() {
        return runGame;
    }

}
