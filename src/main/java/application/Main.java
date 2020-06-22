package application;

import model.Character;
import model.Floor;
import java.io.FileInputStream;
import java.util.LinkedList;
import java.util.List;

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
        List <Integer> li=new LinkedList <>();
        li.add(1);
        li.add(3);
        MainController mc=new MainController(li, "graveyard", stage);
        AnimationTimer at=mc.getGameStage();
        if(at!=null) {
            at.start();
            stage.show();
        }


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

