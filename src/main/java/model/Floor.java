package model;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Floor {
    private String path;
    private Image floor_image;
    private ImageView floor;
    
    public Floor(String path) throws FileNotFoundException {
     this.path = path.toString();
     this.floor_image = new Image(new FileInputStream(this.path));
     this.floor = new ImageView(this.floor_image);
     
     //Setting the position of the image 
     floor.setX(50); 
     floor.setY(25); 
     
     //setting the fit height and width of the image view 
     floor.setFitHeight(455); 
     floor.setFitWidth(500); 
     
     //Setting the preserve ratio of the image view 
     floor.setPreserveRatio(true);  
    }
    
    public ImageView getImageView() {
        return this.floor;
    }
    
    public Image getImage() {
        return this.floor_image;
    }
}
