package application;

import java.io.FileInputStream;
import controllers.animations.AnimatedImage;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    private static final double W = 1280, H = 800;

    @Override
    public void start(Stage primaryStage) throws Exception {
        
        primaryStage.setTitle( "Timeline Example" );
        
        Group root = new Group();
        Scene theScene = new Scene( root );
        primaryStage.setScene( theScene );
     
        Canvas canvas = new Canvas( W, H );
        root.getChildren().add( canvas );
     
        GraphicsContext gc = canvas.getGraphicsContext2D();
     
        Image background = new Image(new FileInputStream("src/main/resources/background/background.png"));
        AnimatedImage knight = new AnimatedImage(0.200);
     
        final long startNanoTime = System.nanoTime();
        
        
     
        new AnimationTimer()
        {
            int x = 100;
            public void handle(long currentNanoTime)
            {
                double t = (currentNanoTime - startNanoTime) / 1000000000.0; 
     
                // background image clears canvas
               gc.drawImage(background, 0, 0 );
               gc.drawImage(knight.getFrame(t), x++, 100);
                
            }
        }.start();
     
        primaryStage.show();
        
    }
    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();

    }

}
