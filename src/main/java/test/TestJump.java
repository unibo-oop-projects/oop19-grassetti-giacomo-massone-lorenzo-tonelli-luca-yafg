package test;

import java.io.FileInputStream;

import controllers.commands.Command;
import controllers.commands.Command.MOVEMENT;
import controllers.commands.Movement;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import model.Character;
import model.Floor;

public class TestJump extends Application{

    private Floor floor;
    private Character c1;
    private Movement m1;
    private static final double W = 1280, H = 800;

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
        boolean goNorth = false;
      
        boolean goWest = false;
        boolean goEast = false;

        floor = new Floor("src/main/resources/character/test.png");
        c1 = new Character("src/main/resources/character/prova.png");
        m1 = new Movement();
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
        Scene scene = new Scene(root,W, H);
        
        //Adding a Key Listener to "scene"
        scene.setOnKeyPressed(new EventHandler<KeyEvent>() {
           

            @Override
            public void handle(KeyEvent event) {
                switch (event.getCode()) {
                    case UP:    goNorth = true; break;
                  
                    case LEFT:  goWest  = true; break;
                    case RIGHT: goEast  = true; break;
                   
                }
            }
        });

        scene.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                switch (event.getCode()) {
                    case UP:    goNorth = false; break;
                  
                    case LEFT:  goWest  = false; break;
                    case RIGHT: goEast  = false; break;
    
                }
            }
        });

        stage.setScene(scene);
        stage.show();

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                
                if (goNorth) m1.move(c1, MOVEMENT.UP);
                
                if (goEast) m1.move(c1, MOVEMENT.RIGHT);
                if (goWest)  m1.move(c1, MOVEMENT.LEFT);
               

                
            }
        };
        timer.start();
    }


    
    public static void main(String[] args) {
        launch();  
    }


}
