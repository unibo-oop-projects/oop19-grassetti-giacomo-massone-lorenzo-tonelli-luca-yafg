package application;


import java.net.URL;
import controller.MainMenuController;
import javafx.application.Application;
import javafx.stage.Stage;
import model.MediaSound;
import model.MediaSound.Sounds;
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

        MediaSound.Sounds.MUSIC_MENU.playMedia(Sounds.MUSIC_MENU);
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
