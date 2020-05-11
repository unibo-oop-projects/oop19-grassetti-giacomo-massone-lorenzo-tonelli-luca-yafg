package test;

import java.io.FileInputStream;

import controllers.commands.PlayerController;
import controllers.update.Settings;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import model.Character;
import model.Floor;

public class TestGraphicsContent extends Application {
    private Floor floor;
    private static final double W = 1280, H = 800;
    private Character player1;
    private Settings updateSettings = new Settings();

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
        
        player1 = new Character("src/main/resources/character/prova.png", 0, 1280,0, 450);
       
        ImageView backgroundImg = new ImageView(new Image(new FileInputStream("src/main/resources/character/background.png")));
        
        /*
        gc.drawImage(backgroundImg, 0 , 0);
        gc.drawImage( floor.getImage(), 0, 1070 );
        */

        //set background
        //root.setBackground(new Background(bkim));
        root.getChildren().add(backgroundImg);
        root.getChildren().add(floor.getImageView());
        root.getChildren().add(player1.getImageView());
        
        //Creating a scene object 
        Scene scene = new Scene(root, W, H);
        new PlayerController(player1, KeyCode.A, KeyCode.D, KeyCode.W, KeyCode.S).register(scene);
        
        //Creating an AnimationTimer to manage correct movements of our character
        AnimationTimer gameLoop = new AnimationTimer() {

            private long lastUpdate = 0 ;
            
            @Override
            public void handle(long now) {

                // The first iteration our Animation Timer does
                if (lastUpdate == 0) {
                    lastUpdate = now ;
                    return ;
                }

                long elapsedNanoSeconds = now - lastUpdate ;
                double elapsedSeconds = elapsedNanoSeconds / 1_000_000_000.0 ;

               // updateSettings.updateCharacters(player1,elapsedSeconds);


                lastUpdate = now ;
            }
        };

        gameLoop.start();
        
        //Setting title to the Stage 
        stage.setTitle("Loading an image");  
        
        //Adding scene to the stage 
        stage.setScene(scene);
        
        //Displaying the contents of the stage
        stage.show();
        
    }
    
    private Settings getSetting() {
        return this.updateSettings;
    }
    
    public static void main(String[] args) {
        launch();  
    }

}
