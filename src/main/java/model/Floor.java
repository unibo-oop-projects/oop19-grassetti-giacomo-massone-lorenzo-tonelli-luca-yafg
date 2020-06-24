/** 
 * This class represents the the playground floor consisting of an image, a position (x,y), height and width.
 * Getter and Setter included.
 * @author Luca Tonelli
 * @version 1.1 
 */
package model;

import java.io.FileNotFoundException;
import javafx.scene.image.Image;
import view.gamefield.Sprite;

public class Floor extends Sprite{
    
    public final static int FLOOR_LINE=(int) application.Main.H-185; 
    
    /**
     * Constructor 
     * Set position (x,y), height and width.
     * @param path required
     * @throws FileNotFoundException if path is not valid.
     */
    public Floor(Image image) throws FileNotFoundException {
     super(0, 0, image);
     
     //setting the fit height and width of the image view 
     this.getImageView().setFitHeight(300);
     
     //Setting the preserve ratio of the image view 
     this.getImageView().setPreserveRatio(true);  
    }
    
    @Override
    /** @return width of the Floor */
    public double getWidth() {
        return getImageView().getFitWidth();
    }
    
    @Override
    /** @return height of the Floor */
    public double getHeight() {
        return getImageView().getFitHeight();
    }
    
    @Override
    /**
     * Set the Height of the Floor
     */
    public void setHeight(double value) {
        getImageView().setFitHeight(value);
    }
    
    @Override
    /**
     * Set the Width of the Floor
     */
    public void setWidth(double value) {
        getImageView().setFitWidth(value);
    }

    
}
