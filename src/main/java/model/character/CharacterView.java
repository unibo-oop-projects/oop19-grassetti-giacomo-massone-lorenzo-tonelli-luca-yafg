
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
}

