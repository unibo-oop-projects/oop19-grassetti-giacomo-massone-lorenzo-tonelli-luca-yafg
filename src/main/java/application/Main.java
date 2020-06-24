package application;


import java.net.URL;
import java.util.LinkedList;
import java.util.List;

import controller.CharacterChooserController;
import controller.MainMenuController;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.factory.GameViewFactoryFX;


/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {
    
    public static final double W = 1280, H = 800;
    public static final double SPAWN_DISTANCE=50; 
    public static boolean startNewGame=true;

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("YAFG");
        stage.show();
        MainMenuController controller = new MainMenuController(new GameViewFactoryFX(stage), stage);
    }  

    public static URL getFXMLURL(String fxmlFile) {
        return ClassLoader.getSystemResource("layouts/" + fxmlFile + ".fxml");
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
