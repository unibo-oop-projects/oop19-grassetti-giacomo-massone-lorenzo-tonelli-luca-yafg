package test;

import java.io.File;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import model.Character;

public class Test_gravity extends Application {
    private Character floor;
    private Character c1;

    public void start(Stage stage) throws Exception {
        File absolutePath = new File("src/main/resources/character/test.png");
        floor = new Character(absolutePath.getAbsolutePath());
        absolutePath = new File("src/main/resources/character/prova.png");
        c1 = new Character(absolutePath.getAbsolutePath());
        
        //Creating parent
       
        
        //Creating a scene object 
        Scene scene = new Scene(new Parent() {}); 
        
        
        //Setting title to the Stage 
        stage.setTitle("Loading an image");  
        
        //Adding scene to the stage 
        stage.setScene(scene);
        
        //Displaying the contents of the stage 
        stage.show(); 
        
    }
    
    public static void main(String[] args) {
        launch();
    }

}
