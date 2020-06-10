
/**
 * A class representing the controller associated to each player currently present on screen
 * @author Lorenzo Massone
 * @version 1.0
 */
package controllers.player_controller;

import controllers.attack.AttackController;
import controllers.attack.AttackController.Attack;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.Character;

public class PlayerController {

    private final Character player;
    private final AttackController atk;
    private final KeyCode leftKey;
    private final KeyCode rightKey;
    private final KeyCode upKey;
    private final KeyCode downKey;
    private final KeyCode lightAtk;
    private final KeyCode strongAtk;
    private final KeyCode specialMove;
    private final static double cooldown = 1.0;
    private long lastUpdate = 0;
    private double elapsedSeconds = 1.0;
    private double elapsedNanoSeconds = 0.0;

    public PlayerController(Character player, KeyCode leftKey, KeyCode rightKey, KeyCode upKey, KeyCode downKey, KeyCode lightAtk,
            KeyCode strongAtk,KeyCode specialMove, AttackController atk) {
        this.player = player;
        this.leftKey = leftKey;
        this.rightKey = rightKey;
        this.upKey = upKey;
        this.downKey = downKey;
        this.lightAtk = lightAtk;
        this.strongAtk = strongAtk;
        this.specialMove=specialMove;
        this.atk = atk;
    }

    /**
     * The method used to register keyboard inputs and to redirect the associated
     * player. Prints used for some low level debug.
     * 
     * @param scene
     *                  used to catch inputs for the character controller
     *                  istantiated
     */
    public void register(Scene scene) {
        scene.addEventHandler(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == leftKey) {
                player.setLeft(true);
                player.setOrientation(false);
            }
            if (e.getCode() == rightKey) {
                player.setRight(true);
                player.setOrientation(true);
            }
            if (e.getCode() == upKey)
                player.setUp(true);
            if (e.getCode() == downKey)
                player.setDown(true);
            if (e.getCode() == lightAtk) {
                this.updateTimer();
                if (canAttack()) {
                    player.setLightAttacking(true);
                    this.atk.attack(Attack.Light);
                    player.getHealt().update();
                    System.out.println("Healt: " + player.getHealt().getCapacity());
                    this.updateTimer();
                }
            }
            if (e.getCode() == strongAtk) {
                this.updateTimer();
                if (canAttack()) {
                    player.setStrongAttacking(true);
                    this.atk.attack(Attack.Strong);
                    player.getHealt().update();
                    System.out.println("Healt: " + player.getHealt().getCapacity());
                    this.updateTimer();
                }
            }if (e.getCode() == this.specialMove) {
                this.atk.attack(Attack.Special);
            }
        });
        
        scene.addEventHandler(KeyEvent.KEY_RELEASED, e -> {
            if (e.getCode() == leftKey)
                player.setLeft(false);
            if (e.getCode() == rightKey)
                player.setRight(false);
            if (e.getCode() == upKey)
                player.setUp(false);
            if (e.getCode() == downKey)
                player.setDown(false);
        });
    }

    /**
     * A method that controls if the character can attack
     * 
     * @return true if the time elapsed is enough to make to the character unable to
     *         "spam" attacks, otherwise false.
     */
    private boolean canAttack() {
        if (elapsedSeconds >= cooldown) {
            return true;
        }
        return false;
    }

    /**
     * A method to update elapsedSeconds, representings the seconds from the last
     * attack
     */
    private void updateTimer() {
        if (lastUpdate == 0) {
            lastUpdate = System.nanoTime();
            return;
        }
        elapsedNanoSeconds = (double) System.nanoTime() - lastUpdate;
        elapsedSeconds = elapsedNanoSeconds / 1_000_000_000.0;
        if (player.isLightAttacking()) {
            lastUpdate = System.nanoTime();
        }
    }


}