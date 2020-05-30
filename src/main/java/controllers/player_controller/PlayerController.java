/**
 * A class representing the controller associated to each player currently present on screen
 * @author Lorenzo Massone
 * @version 1.0
 */
package controllers.player_controller;

import controllers.attack.LightAttack;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.Character;

public class PlayerController {

    private final Character player;
    private final KeyCode leftKey;
    private final KeyCode rightKey;
    private final KeyCode upKey;
    private final KeyCode downKey;
    private final KeyCode attackKey;
    private LightAttack la;
    
    //TODO Make all key 
    public PlayerController(Character player, KeyCode leftKey, KeyCode rightKey, KeyCode upKey, KeyCode downKey, KeyCode attackKey) {
        this.player = player;
        this.leftKey = leftKey;
        this.rightKey = rightKey;
        this.upKey = upKey;
        this.downKey = downKey;
        this.attackKey = attackKey;
    }
    
    public void setLightAttack(LightAttack la) {
        this.la = la;
    }
    
    /**
     * The method used to register keyboard inputs and to redirect the associated player.
     * Prints used for some low level debug.
     * @param scene used to catch inputs for the character controller istantiated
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
            if (e.getCode() == upKey) player.setUp(true);
            if (e.getCode() == downKey) player.setDown(true);
            if (e.getCode() == attackKey) {
                player.setAttacking(true);
                la.hit();
            }
        });
        scene.addEventHandler(KeyEvent.KEY_RELEASED, e -> {
            if (e.getCode() == leftKey) player.setLeft(false);
            if (e.getCode() == rightKey) player.setRight(false);
            if (e.getCode() == upKey) player.setUp(false);
            if (e.getCode() == downKey) player.setDown(false);
            if (e.getCode() == attackKey) player.setAttacking(false);
        });
    }    
}