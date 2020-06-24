package application;


import java.util.LinkedList;
import java.util.List;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.stage.Stage;


/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {
    
    public static final double W = 1280, H = 800;
    public static final double SPAWN_DISTANCE=50; 
    public static boolean startNewGame=true;

    @Override
    public void start(Stage stage) throws Exception {
        Stage st1=new Stage();
        List <Integer> li=new LinkedList <>();
        li.add(3);
        li.add(0);
        MainController mc=new MainController(li, "graveyard", st1);
        AnimationTimer at=mc.getGameStage();
                
        if(at!=null) {
            at.start();
            st1.show();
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

