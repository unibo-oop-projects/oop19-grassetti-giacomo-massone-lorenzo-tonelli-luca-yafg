/**
 * @author Giacomo Grassetti
 * @version 1.0 
 * This class represent a Character.
 * 
 */

package model;

import java.io.FileInputStream; 
import java.io.FileNotFoundException;
import java.net.URL;

import javafx.application.Application; 
import javafx.scene.Group; 
import javafx.scene.Scene; 
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;  
import javafx.stage.Stage;  
public class Character {

    private String path;
    private Image sprite_image;
    private ImageView sprite;
    
    public Character(String path) throws FileNotFoundException {
     this.path = path.toString();
     this.sprite_image = new Image(new FileInputStream(this.path));
     this.sprite = new ImageView(this.sprite_image);
     
     //Setting the position of the image 
     sprite.setX(50); 
     sprite.setY(25); 
     
     //setting the fit height and width of the image view 
     sprite.setFitHeight(455); 
     sprite.setFitWidth(500); 
     
     //Setting the preserve ratio of the image view 
     sprite.setPreserveRatio(true);  
    }
    
    public ImageView getImageView() {
        return this.sprite;
    }
    
    public Image getImage() {
        return this.sprite_image;
    }
    
    
    

}
