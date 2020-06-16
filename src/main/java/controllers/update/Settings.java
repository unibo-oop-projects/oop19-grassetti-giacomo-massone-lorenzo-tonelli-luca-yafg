/**
 * A class representing the utility methods necessary to opportunely manage the drawing of sprites and the update of
 * characters'coordinates.
 * @author Lorenzo Massone
 * @author Luca Tonelli
 * @version 1.1
 */
package controllers.update;

import controllers.animations.AnimatedImage;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.scene.canvas.GraphicsContext;
import model.Character;

public class Settings {

    private final static int COLLISION_BOUNDS = 125;

    private int lightAtkIndex = 0;
    private int strongAtkIndex = 0;
    private boolean stopLightAtk=true;
    private boolean stopStrongAtk=true;
    Service <Void> waitLightAtkTime=new Service<Void>() {
        @Override
        protected Task<Void> createTask() {
            return new Task<Void>() {
                protected Void call() throws Exception {
                  stopLightAtk=false;     
                  try {
                      // la sleep va dentro il try
                      Thread.sleep(40);
                  } catch (InterruptedException interrupted) {
                      if (isCancelled()) {
                          // per permettere che questo Thread venga rilanciato eventualmente
                          stopLightAtk=true;     
                          updateMessage("Cancelled");
                      }
                  }
                  stopLightAtk=true;     
                return null;
                }
            };
        }
    };
    Service <Void> waitStrongAtkTime=new Service<Void>() {
        @Override
        protected Task<Void> createTask() {
            return new Task<Void>() {
                protected Void call() throws Exception {
                  stopStrongAtk=false;     
                  try {
                      // la sleep va dentro il try
                      Thread.sleep(40);
                  } catch (InterruptedException interrupted) {
                      if (isCancelled()) {
                          // per permettere che questo Thread venga rilanciato eventualmente
                          stopStrongAtk=true;     
                          updateMessage("Cancelled");
                      }
                  }
                  stopStrongAtk=true;     
                return null;
                }
            };
        }
    };
    
   
    /**
     * Updates the current position of the character based to the current speed and
     * to the elapsed time.
     * 
     * @param c
     *                           is the character that has to be moved
     * @param elapsedSeconds
     *                           since the last call of the method
     */
    public void updateCharacterPosition(final Character c1, final Character c2, double elapsedSeconds) {
        int horiz = 0;
        int vert = 0;

        if (c1.getX() == c2.getX() && c1.getY() == c2.getY() && c1.getX() == c1.getMinX()) {
            c2.setX(c2.getX() + c2.getWidth() - Settings.COLLISION_BOUNDS);
        }
        if (c1.getX() == c2.getX() && c1.getY() == c2.getY() && c1.getX() == c1.getMaxX()) {
            c2.setX(c2.getX() - c2.getWidth() + Settings.COLLISION_BOUNDS);
        }

        if (c1.isLeft() && this.collisionsControlerLeft(c1, c2))
            horiz = horiz - 3;

        if (c1.isRight() && this.collisionsControlerRight(c1, c2))
            horiz = horiz + 3;

        c1.setX(c1.clamp(c1.getX() + horiz * c1.getSpeed() * elapsedSeconds, c1.getMinX(), c1.getMaxX()));

        if (c1.isUp() && !c1.getJumpStatement()) {
            c1.setJumpStatement(true);
        }
        if (c1.getJumpStatement()) {
            vert -= c1.getJumpSpeed();// Move the player on the y-axis based on the strength of the jump.
            c1.setJumpSpeed(c1.getJumpSpeed() - 0.35);
        }
        if (c1.getY() >= c1.getMaxY()) {
            c1.setJumpSpeed(6);
            c1.setJumpStatement(false);
            c1.setY(c1.getMaxY());
        }
        if (c1.isDown())
            vert = vert + 1;

        c1.setY(c1.clamp(c1.getY() + vert * c1.getSpeed() * elapsedSeconds, c1.getMinY(), c1.getMaxY()));
    }

    /**
     * A method to draw the right frame according to the current action the player
     * is currently doing.
     * 
     * @param gc
     *                           is the GraphicsContext we are drawing in
     * @param animation
     *                           is the AnimatedImage associated with the player we
     *                           have to move
     * @param elapsedSeconds
     *                           are the seconds elapsed since the first launch of
     *                           the AnimationTimer
     */
    public void drawPlayer(GraphicsContext gc, AnimatedImage animation, double elapsedSeconds) {
        Character player = animation.getPlayer();
        double x = player.getX();
        double y = player.getY();
        
        if (player.isLightAttacking() ) {
            if (player.isOrientation()) {
                gc.drawImage(animation.getLightAttackFrame(this.lightAtkIndex), x, y);
            } else {
                gc.drawImage(animation.getLightAttackFrame(this.lightAtkIndex), x + Settings.COLLISION_BOUNDS, y,
                        -(animation.getLightAttackFrame(this.lightAtkIndex).getWidth()),
                        animation.getLightAttackFrame(this.lightAtkIndex).getHeight());
            }
            if(this.stopLightAtk) {
                this.lightAtkIndex++;
                this.waitLightAtkTime.restart();
            }
            if (this.lightAtkIndex >= animation.getLightAtkSize() ) {
                this.lightAtkIndex = 0;
                player.setLightAttacking(false);
            }
        } else if (player.isStrongAttacking()) {
            if (player.isOrientation()) {
                gc.drawImage(animation.getStrongAttackFrame(this.strongAtkIndex), x, y);
            } else {
                gc.drawImage(animation.getStrongAttackFrame(this.strongAtkIndex), x + Settings.COLLISION_BOUNDS, y,
                        -(animation.getStrongAttackFrame(this.strongAtkIndex).getWidth()),
                        animation.getStrongAttackFrame(this.strongAtkIndex).getHeight());
            }
            if(this.stopStrongAtk) {
                this.strongAtkIndex++;
                this.waitStrongAtkTime.restart();
            }
            if (this.strongAtkIndex >= animation.getStrongAtkSize()) {
                this.strongAtkIndex = 0;
                player.setStrongAttacking(false);
            } 
        } else if (player.isUp()) {
            if (player.isOrientation()) {
                gc.drawImage(animation.getJumpFrame(elapsedSeconds), x, y);
            } else {
                gc.drawImage(animation.getJumpFrame(elapsedSeconds), x + Settings.COLLISION_BOUNDS, y,
                        -(animation.getJumpFrame(elapsedSeconds).getWidth()), animation.getJumpFrame(elapsedSeconds).getHeight());
            }
        } else if (player.isRight() && !player.getJumpStatement()) {
            gc.drawImage(animation.getWalkingFrame(elapsedSeconds), x, y);
        } else if (player.isLeft() && !player.getJumpStatement()) {
            gc.drawImage(animation.getWalkingFrame(elapsedSeconds), x + Settings.COLLISION_BOUNDS, y,
                    -(animation.getWalkingFrame(elapsedSeconds).getWidth()),
                    animation.getWalkingFrame(elapsedSeconds).getHeight());
        } else {
            if (player.isOrientation()) {
                gc.drawImage(animation.getIdleFrame(elapsedSeconds), x, y);
            } else {
                gc.drawImage(animation.getIdleFrame(elapsedSeconds), x + Settings.COLLISION_BOUNDS, y,
                        -(animation.getIdleFrame(elapsedSeconds).getWidth()), animation.getIdleFrame(elapsedSeconds).getHeight());
            }
        }
    }

    public boolean collisionsControlerRight(final Character c1, final Character c2) {
        if (this.determinateFirstCharacterPosition(c1.getX(), c2.getX())) {
            if (c1.getX() + c1.getWidth() - Settings.COLLISION_BOUNDS > c2.getX() && c1.isRight()
                    && this.collisionsControlerJump(c1, c2) && this.collisionsControlerUnder(c1, c2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean collisionsControlerLeft(final Character c1, final Character c2) {
        if (this.determinateFirstCharacterPosition(c2.getX(), c1.getX())) {
            if (c1.getX() + Settings.COLLISION_BOUNDS < c2.getX() + c2.getWidth() && c1.isLeft()
                    && this.collisionsControlerJump(c1, c2) && this.collisionsControlerUnder(c1, c2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean collisionsControlerJump(final Character c1, final Character c2) {

        if (c1.getY() - Settings.COLLISION_BOUNDS -50 + c1.getHeight() < c2.getY() && c1.getJumpStatement()) {
            return false;

        }
        return true;

    }

    public boolean collisionsControlerUnder(final Character c1, final Character c2) {

        if (c2.getY() - Settings.COLLISION_BOUNDS + c1.getHeight() < c1.getY() && c2.getJumpStatement()) {
            return false;

        }
        return true;

    }

    public boolean determinateFirstCharacterPosition(final double x1, final double x2) {
        return (x1 > x2) ? false : true;
    }

}
