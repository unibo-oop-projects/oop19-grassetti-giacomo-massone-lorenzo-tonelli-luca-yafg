package test;

import java.io.File;
import java.io.FileInputStream;

import javafx.application.Application;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import model.Character;
import model.Floor;

public class TestGraphicsContent extends Application {
    private Floor floor;
    private Character c1;

    public void start(Stage stage) throws Exception {
       
        Group root = new Group();
        root.setId("pane");
       
        /*BackgroundImage bkim = new BackgroundImage(new Image(new FileInputStream("src/main/resources/character/background.png")), 
                BackgroundRepeat.REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        */
        //stage.setFullScreen(true);
        /*Canvas canvas = new Canvas(1920, 1080);
        root.getChildren().add( canvas );
        */
        //GraphicsContext gc = canvas.getGraphicsContext2D();
        
        floor = new Floor("src/main/resources/character/test.png");
        c1 = new Character("src/main/resources/character/prova.png");
        ImageView backgroundImg = new ImageView(new Image(new FileInputStream("src/main/resources/character/background.png")));
        
        /*
        gc.drawImage(backgroundImg, 0 , 0);
        gc.drawImage( floor.getImage(), 0, 1070 );
        */

        //set background
        //root.setBackground(new Background(bkim));
        root.getChildren().add(backgroundImg);
        root.getChildren().add(floor.getImageView());
        root.getChildren().add(c1.getImageView());
        
        //Creating a scene object 
        Scene scene = new Scene(root, stage.getHeight(), stage.getWidth());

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
