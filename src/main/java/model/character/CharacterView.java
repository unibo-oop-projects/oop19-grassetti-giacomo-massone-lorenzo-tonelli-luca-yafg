
package model.character;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CharacterView {
    
    /*
     * This class must be deleted. Already been replaced by Sprite and FixedSprite.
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

