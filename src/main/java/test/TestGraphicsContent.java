package test;

import java.io.FileInputStream;

import controllers.commands.Command;
import controllers.commands.Movement;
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

public class TestGraphicsContent extends Application {
    private static final double W_STAGE = 1280, H_STAGE = 800;
    private Floor floor;
    private Character c1;
    private Movement m1;
    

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
        Scene scene = new Scene(root, W_STAGE, H_STAGE);
        
        //Set Height and Width FLOOR
        floor.setWidth(W_STAGE);
        floor.setY(H_STAGE-floor.getHeight()/2);
        
        //Adding a Key Listener to "scene"
        scene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                switch (event.getText()) {
                case "w":
                    m1.move(c1, Command.MOVEMENT.UP);
                    System.out.println("Up");
                    break;
                case "s":
                    m1.move(c1, Command.MOVEMENT.DOWN);
                    System.out.println("Down");
                    break;
                case "d":
                    m1.move(c1, Command.MOVEMENT.RIGHT);
                    System.out.println("Right");
                    break;
                case "a":
                    m1.move(c1, Command.MOVEMENT.LEFT);
                    System.out.println("Left");
                    break;
                case "c":
                    System.out.println("Light Attack");
                    break;
                case "v":
                    System.out.println("Heavy Attack");
                    break;
                case "b":
                    System.out.println("Special Move");
                    break;
                }
            }
        });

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
