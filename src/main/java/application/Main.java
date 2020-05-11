package application;

import model.Floor;
import model.Character;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import controllers.animations.AnimatedImage;
import controllers.commands.PlayerController;
import controllers.update.Settings;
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

    private static final double W = 1280, H = 800;

    @Override
    public void start(Stage stage) throws Exception {

        stage.setTitle("YAFG");

        Group root = new Group();
        Scene scene = new Scene(root);
        stage.setScene(scene);

        // Managing canvas
        Canvas canvas = new Canvas(W, H);
        root.getChildren().add(canvas);

        // Initiate the classes necessary to animate our entities
        GraphicsContext gc = canvas.getGraphicsContext2D();
        AnimatedImage player1Sprite;
        AnimatedImage player2Sprite;

        // Set the background image
        Image background = new Image(new FileInputStream("src/main/resources/background/background.png"));

        // Management of the floor dimensions
        Floor floor = new Floor("src/main/resources/floor/test.png");
        floor.setWidth(W);
        floor.setY(H - floor.getHeight() / 2);

        // Istantiate players
        Character player1 = new Character("src/main/resources/characters/player1/walking/Run__000.png", 0, 1280, 0, 800);
        player1.setX(110);
        player1.setY(200);
        Character player2 = new Character("src/main/resources/characters/player1/walking/Run__000.png", 0, 1280, 0, 800);
        player1.setX(610);
        player1.setY(200);

        // Istantiate controllers for Characters and screen updater
        new PlayerController(player1, KeyCode.A, KeyCode.D, KeyCode.W, KeyCode.S).register(scene);
        player1Sprite = new AnimatedImage();
        new PlayerController(player2, KeyCode.H, KeyCode.K, KeyCode.U, KeyCode.J).register(scene);
        player2Sprite = new AnimatedImage();
        Settings st = new Settings();

        final long startNanoTime = System.nanoTime();
        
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
                gc.drawImage(background, 0, 0);
                gc.drawImage(floor.getImage(), 0, H - floor.getHeight() / 2);
                st.updateCharacterPosition(player1,player2, player1Sprite, elapsedSeconds,(H - floor.getHeight() / 2)-player1.getHeight());
                st.updateCharacterPosition(player2,player1, player1Sprite, elapsedSeconds,(H - floor.getHeight() / 2)-player1.getHeight());
                if(player1.isRight()) {
                    gc.drawImage(player1Sprite.getWalkingFrame(t), player1.getX(), player1.getY());
                } else {
                    gc.drawImage(player1Sprite.getIdleFrame(t), player1.getX(), player1.getY());
                }
                if(player2.isRight()) {
                    gc.drawImage(player2Sprite.getWalkingFrame(t), player2.getX(), player2.getY());
                } else {
                    gc.drawImage(player2Sprite.getIdleFrame(t), player2.getX(), player2.getY());
                }
                lastUpdate = currentNanoTime;
            }
        }.start();

        stage.show();
    }

    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();
    }

}
