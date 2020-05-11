/**
 * A class representing the utility methods necessary to opportunely manage the drawing of sprites
 * and the update of characters'coordinates.
 * @author Lorenzo Massone
 * @author Luca Tonelli
 * @version 1.1
 */
package controllers.update;

import controllers.animations.AnimatedImage;
import javafx.scene.canvas.GraphicsContext;
import model.Character;

public class Settings {
    
    /**
     * Updates the current position of the character based to the current speed and to the elapsed time.
     * @param c is the character that has to be moved
     * @param elapsedSeconds since the last call of the method
     */
    public void updateCharacterPosition (final Character c, double elapsedSeconds){
        int horiz = 0 ;
        int vert = 0 ;
                
        if (c.isLeft()) horiz = horiz - 3 ;
        
        if (c.isRight()) horiz = horiz + 3 ;
        
        c.setX(c.clamp(c.getX() + horiz * c.getSpeed() * elapsedSeconds, c.getMinX(), c.getMaxX()));

        if (c.isUp() && !c.getJumpStatement()) {
            c.setJumpStatement(true);
        }
        if(c.getJumpStatement()) {
            vert-=c.getJumpSpeed();// Move the player on the y-axis based on the strength of the jump.
            c.setJumpSpeed(c.getJumpSpeed()-0.45);
        }
        if(c.getY() >= 450) {
            c.setJumpSpeed(12);
            c.setJumpStatement(false);
            c.setY(450);
        }
        if (c.isDown()) vert = vert + 1 ;

        c.setY(c.clamp(c.getY() + vert * c.getSpeed() * elapsedSeconds, c.getMinY(), c.getMaxY()));
    }
    
    /**
     * A method to draw the right frame according to the current action the player is currently doing.
     * @param gc is the GraphicsContext we are drawing in
     * @param animation is the AnimatedImage associated with the player we have to move
     * @param elapsedSeconds are the seconds elapsed since the first launch of the AnimationTimer
     */
    public void drawPlayer(GraphicsContext gc, AnimatedImage animation, double elapsedSeconds) {
        Character player = animation.getPlayer();
        double x = player.getX();
        double y = player.getY();
        
        if (player.isAttacking()) {
            // a cycle to test the idea of completing the entire attack animation
            for (int i = 0; i < 9; i++) {
                gc.drawImage(animation.getAttackFrame(elapsedSeconds+i), x, y);   
            }
        } else if(player.isUp()) {
            for (int i = 0; i < 9; i++) {
                gc.drawImage(animation.getJumpFrame(elapsedSeconds+i), x, y);   
            }
        } else if(player.isRight()) {
            gc.drawImage(animation.getWalkingFrame(elapsedSeconds), x, y);
        } else {
            gc.drawImage(animation.getIdleFrame(elapsedSeconds), x, y);
        }
    }

}
