package model.character;

import controllers.animations.AnimatedImage;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.Character;

public class CharacterView {
    /*
     * This class must later be moved in the view package accordingly to the needs of the MVC pattern
     */
    private ImageView sprite;
    private Image spriteImage;
    
    public CharacterView(ImageView s, Image si) {
        this.sprite = s;
        this.spriteImage = si;
    }
    
    /** @return the ImageView related to the path */
    public ImageView getImageView() {
        return this.sprite;
    }

    /** @return the Image related to the path */
    public Image getImage() {
        return this.spriteImage;
    }

    /**
     * A method to update the current frame of this character
     * 
     * @param nextFrame is the image that will substitute the current frame
     */
    public void setImage(Image nextFrame) {
        this.spriteImage = nextFrame;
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
                gc.drawImage(animation.getLightAttackFrame(elapsedSeconds+i), x, y);   
            }
        } else if(player.isUp()) {
            for (int i = 0; i < 9; i++) {
                gc.drawImage(animation.getJumpFrame(elapsedSeconds+i), x, y);   
            }
        } else if(player.isRight() && !player.getJumpStatement()) {
            gc.drawImage(animation.getWalkingFrame(elapsedSeconds), x, y);
        } else {
            gc.drawImage(animation.getIdleFrame(elapsedSeconds), x, y);
        }
    }
    
}
