package application;

import model.Character;
import model.Floor;
import java.io.FileInputStream;
import controller.animations.AnimatedImage;
import controller.attack.AttackController;
import controller.player_controller.PlayerController;
import controller.CharacterView;
import controller.Settings;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;


/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {
    
    public static final double W = 1280, H = 800;
    public static final double SPAWN_DISTANCE=50;  
    @Override
    public void start(Stage stage) throws Exception {

        Game actualGame=GameBuilder.newBuilder(stage)
                .background("src/main/resources/background/graveyard/background.png")
                .floor("src/main/resources/background/graveyard/floor.png")
                .characters(1,2)
                .build();
        long startNanoTime=actualGame.getStartNanoTime();
        GraphicsContext gc=actualGame.getGc();
        Image background=actualGame.getBackground();
        Character player1=actualGame.getPlayer1();
        Character player2=actualGame.getPlayer2();
        Settings st1=actualGame.getSt1();
        Settings st2=actualGame.getSt2();
        Floor floor=actualGame.getFloor();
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
                st1.drawPlayer(t,player1);
                st2.drawPlayer(t,player2);

                lastUpdate = currentNanoTime;
            }
        }.start();

        actualGame.getStage().show();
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

