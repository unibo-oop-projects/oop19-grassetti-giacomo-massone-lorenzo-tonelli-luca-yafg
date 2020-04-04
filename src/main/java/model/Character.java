/**
 * @author Giacomo Grassetti
 * @version 1.1 
 * This class represent a Character.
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
    
    public Character(String path) throws FileNotFoundException {
        this.path = path.toString();
        this.sprite_image = new Image(new FileInputStream(this.path));
        this.sprite = new ImageView(this.sprite_image); 
        
        //Setting the position of the image default
        sprite.setX(50); 
        sprite.setY(25); 
        
        //setting the fit height and width of the image view default 
        sprite.setFitHeight(455); 
        sprite.setFitWidth(500); 
        
        //Setting the preserve ratio of the image view  default
        sprite.setPreserveRatio(true);  
    }
    
    public ImageView getImageView() {
        return this.sprite;
    }
    
    public Image getImage() {
        return this.sprite_image;
    }
    
    public void setX(int value){
        this.sprite.setX(value);
    }
    
    public void setY(int value){
        this.sprite.setY(value);
    }
    
    
    

}
