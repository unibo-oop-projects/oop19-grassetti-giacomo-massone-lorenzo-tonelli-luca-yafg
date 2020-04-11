/**
 * This class represents a personage consisting of an image,
 * a position (x,y), height and width.
 * Getter and Setter included
 * @author Giacomo Grassetti
 * @version 1.1 
 * 
 */

package model;

import java.io.FileInputStream; 
import java.io.FileNotFoundException;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Character {

    private String path;
    private Image sprite_image;
    private ImageView sprite;
    
    /**
     * Constructor 
     * Set position (x,y), height and width.
     * @param path required
     * @throws FileNotFoundException if path is not valid.
     */
    
    public Character(String path) throws FileNotFoundException {
        this.path = path.toString();
        this.sprite_image = new Image(new FileInputStream(this.path));
        this.sprite = new ImageView(this.sprite_image); 
        
        //Setting the position of the image default
        sprite.setX(50);
        sprite.setY(450);
        
        //setting the fit height and width of the image view default 
        sprite.setFitHeight(400); 
        sprite.setFitWidth(200); 
        
        //Setting the preserve ratio of the image view  default
        sprite.setPreserveRatio(true);  
    }
    
    /** @return the ImageView related to the path */
    public ImageView getImageView() {
        return this.sprite;
    }
    
    /** @return the Image related to the path */
    public Image getImage() {
        return this.sprite_image;
    }
    
    /** set position x of the Character */
    public void setX(int value){
        this.sprite.setX(value);
        
    }
    
    /** set position y of the Character */
    public void setY(int value){
        this.sprite.setY(value);
    }
    
    /** set position x of the Character */
    public double getX() {
        return this.sprite.getX();
    }
    
    /** @return position y of the Character  */
    public double getY() {
        return this.sprite.getY();
    }
    
    /** @return width of the Character */
    public double getWidth() {
        return this.sprite.getFitWidth();
    }
    
    /** @return height of the Character */
    public double getHeight() {
        return this.sprite.getFitHeight();
    }
    
}
