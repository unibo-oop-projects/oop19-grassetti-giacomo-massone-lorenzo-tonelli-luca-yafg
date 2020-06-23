package application;


import java.net.URL;
import java.util.LinkedList;
import java.util.List;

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

        Group root = new Group();
        Scene scene = new Scene(root);
        stage.setScene(scene);
//        stage.show();
        
        List <Integer> li=new LinkedList <>();
        li.add(0);
        li.add(2);
        MainController mc=new MainController(li, "graveyard", stage);
        AnimationTimer at=mc.getGameStage();
                
        if(at!=null) {
            at.start();
            stage.show();
        }
                
//        MainMenuController controller = new MainMenuController(new GameViewFactoryFX(root), stage);
       
        
    }  

    public static URL getFXMLURL(String lowerCase) {
        return ClassLoader.getSystemResource("layouts/");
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

