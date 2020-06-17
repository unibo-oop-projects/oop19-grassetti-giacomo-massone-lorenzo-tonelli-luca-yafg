
package application;

import model.Character;
import model.Floor;

import java.io.File;
import java.io.FileInputStream;

import controllers.animations.AnimatedImage;
import controllers.attack.AttackController;
import controllers.player_controller.PlayerController;
import controllers.update.Settings;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {
    
    public static final double W = 1280, H = 800;
    public static final double SPAWN_DISTANCE=50;  
    @Override
    public void start(Stage stage) throws Exception {

        stage.setTitle("YAFG");

        /*
        Media sound = new Media(new File("src/main/resources/music/musicFight.mp3").toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.setVolume(0.5);
        mediaPlayer.play();
        */
        Group root = new Group();
        Scene scene = new Scene(root);
        stage.setScene(scene);

        // Managing canvas
        Canvas canvas = new Canvas(W, H);
        root.getChildren().add(canvas);


        // Initiate the classes necessary to animate our entities
        GraphicsContext gc = canvas.getGraphicsContext2D();

        AnimatedImage animation1;
        AnimatedImage animation2;

        // Set the background image
        Image background = new Image(new FileInputStream("src/main/resources/background/forest/background.png"));
        
        // Management of the floor dimensions
        Floor floor = new Floor("src/main/resources/background/forest/floor.png");
        floor.setWidth(W);
        floor.setHeight(floor.getImage().getHeight());
        floor.setY(H-floor.getImage().getHeight());

        // Istantiate players
        Character player1 = new Character("src/main/resources/characters/player2/idle/Idle_000.png", 0, W, 0,model.Floor.FLOOR_LINE, true,2);
        player1.setX(SPAWN_DISTANCE);
        player1.setY(player1.getMaxY());
        root.getChildren().add(player1.getBar().getProgressBar().getHealthRectangle());
        root.getChildren().add(player1.getBar().getProgressBar().getFuryRectangle());
        player1.getBar().updateFury(0);
        Character player2 = new Character("src/main/resources/characters/player3/idle/Idle_000.png", 0, W, 0, model.Floor.FLOOR_LINE, false,3);
        player2.setX(W-SPAWN_DISTANCE);
        player2.setY(player2.getMaxY());
        root.getChildren().add(player2.getBar().getProgressBar().getHealthRectangle());
        root.getChildren().add(player2.getBar().getProgressBar().getFuryRectangle());
        player2.getBar().updateHealth(0);
        player2.getBar().updateFury(0);
        
        // Istantiate controllers for Characters and screen updater

        Settings st1 = new Settings();
        Settings st2 = new Settings();

        AttackController atk1 = new AttackController(player1, player2, st1);
        PlayerController ctrl1 = new PlayerController(player1, KeyCode.A, KeyCode.D, KeyCode.W, KeyCode.S, KeyCode.K, KeyCode.J,KeyCode.C, atk1);
        ctrl1.register(scene);
        animation1 = new AnimatedImage(player1, 2);
        AttackController atk2 = new AttackController(player2, player1, st2);
        PlayerController ctrl2 = new PlayerController(player2, KeyCode.LEFT, KeyCode.RIGHT, KeyCode.UP, KeyCode.DOWN, KeyCode.L,KeyCode.Z, KeyCode.O, atk2);
        ctrl2.register(scene);
        animation2 = new AnimatedImage(player2, 3);

        final long startNanoTime = System.nanoTime();
        System.out.println(System.nanoTime());
        
        
        new AnimationTimer() {
            
            private long lastUpdate = 0;

            public void handle(long currentNanoTime) {
                
                // The first iteration our Animation Timer does
                if (lastUpdate == 0) {
                    lastUpdate = currentNanoTime;
                    return;
                }

                double t = (currentNanoTime - startNanoTime) / 1000000000.0;
                double elapsedNanoSeconds = (double) currentNanoTime - lastUpdate;
                double elapsedSeconds = elapsedNanoSeconds / 1_000_000_000.0;

                
                // background image clears canvas
                gc.drawImage(background, 0, 0,W,H);
                gc.drawImage(floor.getImage(), 0, floor.getY(),floor.getWidth(),floor.getHeight());

                // we use the settings class to update the sprites coordinates and their
                // representation on screen
                st1.updateCharacterPosition(player1, player2, elapsedSeconds);
                st2.updateCharacterPosition(player2, player1, elapsedSeconds);
                st1.drawPlayer(gc, animation1, t);
                st2.drawPlayer(gc, animation2, t);

                lastUpdate = currentNanoTime;
            }
        }.start();

        stage.show();
    }

    /**
     * 
     * @param args
     *                 unused
     */
    public static void main(final String[] args) {
        launch();
    }

}

