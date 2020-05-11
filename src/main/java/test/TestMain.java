package test;

import java.io.FileInputStream;

import controllers.player_controller.PlayerController;
import controllers.update.Settings;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import model.Character;
import model.Floor;

public class TestMain extends Application {
    
    private static final double W_STAGE = 1280, H_STAGE = 800;
    private static final double W = 1280, H = 800;
    private Floor floor;
    private Character player1, player2;
    private Settings st = new Settings();
    
    @Override
    public final void start(final Stage stage) throws Exception {
        
        // JavaFX group and canvas
        Group root = new Group();
        Canvas canvas = new Canvas(W, H);
        root.getChildren().add(canvas);
        root.setId("pane");
        
        // Setting pngs for the entities of the JavaFX panel
        floor = new Floor("src/main/resources/floor/test.png");
        player1 = new Character("src/main/resources/characters/player1/walk_1.png", 0, 1280, 0, 800);
        player2 = new Character("src/main/resources/characters/player2/Idle.png", 0, 1280, 0, 800);
        ImageView backgroundImg = new ImageView(new Image(new FileInputStream("src/main/resources/background/background.png")));
        
        //Add our entities to the the group
        root.getChildren().add(backgroundImg);
        root.getChildren().add(floor.getImageView());
        root.getChildren().add(player1.getImageView());
        root.getChildren().add(player2.getImageView());

        //Setting player 2 position
        player2.setX(800);

        // Set Height and Width FLOOR
        floor.setWidth(W_STAGE);
        floor.setY(H_STAGE - floor.getHeight() / 2);
        
        Scene scene = new Scene(root, W, H);
        stage.setScene(scene);
        //new PlayerController(player1, KeyCode.A, KeyCode.D, KeyCode.W, KeyCode.S).register(scene);
        //new PlayerController(player2, KeyCode.LEFT, KeyCode.RIGHT, KeyCode.UP, KeyCode.DOWN).register(scene);

        // Creating an AnimationTimer to manage correct movements of our character
        AnimationTimer gameLoop = new AnimationTimer() {

            private long lastUpdate = 0;

            @Override
            public void handle(final long currentTime) {

                // The first iteration our Animation Timer does
                if (lastUpdate == 0) {
                    lastUpdate = currentTime;
                    return;
                }
                
                // we manage the time of our AnimationTimer
                double elapsedNanoSeconds = (double)currentTime - lastUpdate;
                double elapsedSeconds = elapsedNanoSeconds / 1_000_000_000.0;
                //st.updateCharacters(player1, elapsedSeconds);
                lastUpdate = currentTime;
            }
        };

        gameLoop.start();
        

        // Setting title to the Stage
        stage.setTitle("Loading an image");

        // Adding scene to the stage
        stage.setScene(scene);
        
        // Displaying the contents of the stage
        stage.show();

    }

    public static void main(final String[] args) {
        launch();
    }

}
