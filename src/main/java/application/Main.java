package application;

import model.Character;
import model.Floor;
import view.factory.GameViewFactoryFX;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector.Characteristics;

import com.sun.javafx.collections.ObservableMapWrapper;

import controller.animations.AnimatedImage;
import controller.attack.AttackController;
import controller.player_controller.PlayerController;
import controller.CharacterChooserController;
import controller.CharacterView;
import controller.MainMenuController;
import controller.Settings;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableMap;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Pair;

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
        Media sound = new Media(new File("C:\\Users\\giaco\\Desktop\\music.mp3").toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.play();
        */
//        Group root = new Group();
//        Scene scene = new Scene(root);
//        stage.setScene(scene);
//
//        // Managing canvas
//        Canvas canvas = new Canvas(W, H);
//        root.getChildren().add(canvas);
//
//
//        // Initiate the classes necessary to animate our entities
//        GraphicsContext gc = canvas.getGraphicsContext2D();
//
//        AnimatedImage animation1;
//        AnimatedImage animation2;
//
//        // Set the background image
//        Image background = new Image(new FileInputStream("src/main/resources/background/forest/background.png"));
//        
//        // Management of the floor dimensions
//        Floor floor = new Floor("src/main/resources/background/forest/floor.png");
//        floor.setWidth(W);
//        floor.setHeight(floor.getImage().getHeight());
//        floor.setY(H-floor.getImage().getHeight());
//
//        // Istantiate players
//        Character player1 = new Character("src/main/resources/characters/player2/idle/Idle_000.png" ,true,2);
//        player1.setX(SPAWN_DISTANCE);
//        player1.setY(Floor.FLOOR_LINE-player1.getImage().getHeight());
//        root.getChildren().add(player1.getBar().getProgressBar().getHealthRectangle());
//        root.getChildren().add(player1.getBar().getProgressBar().getFuryRectangle());
//        player1.getBar().updateFury(0);
//        Character player2 = new Character("src/main/resources/characters/player3/idle/Idle_000.png", false,3);
//        player2.setX(W-SPAWN_DISTANCE);
//        player2.setY(Floor.FLOOR_LINE-player2.getImage().getHeight());
//        root.getChildren().add(player2.getBar().getProgressBar().getHealthRectangle());
//        root.getChildren().add(player2.getBar().getProgressBar().getFuryRectangle());
//        player2.getBar().updateHealth(0);
//        player2.getBar().updateFury(0);
//        
//        animation1 = new AnimatedImage(player1, 2);
//        animation2 = new AnimatedImage(player2, 3);
//        // Istantiate controllers for Characters and screen updater
//        
//        CharacterView cv1= new CharacterView(gc,animation1);
//        CharacterView cv2= new CharacterView(gc,animation2);
//        
//        Settings st1 = new Settings(cv1,floor);
//        Settings st2 = new Settings(cv2,floor);
//        
//        AttackController atk1 = new AttackController(player1, player2, st1);
//        PlayerController ctrl1 = new PlayerController(player1, KeyCode.A, KeyCode.D, KeyCode.W, KeyCode.S, KeyCode.K, KeyCode.J,KeyCode.C, atk1);
//        ctrl1.register(scene);
//        
//        AttackController atk2 = new AttackController(player2, player1, st2);
//        PlayerController ctrl2 = new PlayerController(player2, KeyCode.LEFT, KeyCode.RIGHT, KeyCode.UP, KeyCode.DOWN, KeyCode.L,KeyCode.Z, KeyCode.O, atk2);
//        ctrl2.register(scene);
//        
//       
//        final long startNanoTime = System.nanoTime();
//        System.out.println(System.nanoTime());
//        
//        
//        new AnimationTimer() {
//            
//            private long lastUpdate = 0;
//
//            public void handle(long currentNanoTime) {
//                
//                // The first iteration our Animation Timer does
//                if (lastUpdate == 0) {
//                    lastUpdate = currentNanoTime;
//                    return;
//                }
//
//                double t = (currentNanoTime - startNanoTime) / 1000000000.0;
//                double elapsedNanoSeconds = (double) currentNanoTime - lastUpdate;
//                double elapsedSeconds = elapsedNanoSeconds / 1_000_000_000.0;
//
//                
//                // background image clears canvas
//                gc.drawImage(background, 0, 0,W,H);
//                gc.drawImage(floor.getImage(), 0, floor.getY(),floor.getWidth(),floor.getHeight());
//
//                // we use the settings class to update the sprites coordinates and their
//                // representation on screen
//                st1.updateCharacterPosition(player1, player2, elapsedSeconds);
//                st2.updateCharacterPosition(player2, player1, elapsedSeconds);
//                st1.drawPlayer(t,player1);
//                st2.drawPlayer(t,player2);
//
//                lastUpdate = currentNanoTime;
//            }
//        }.start();



      Group root = new Group();
      Scene scene = new Scene(root);
      stage.setScene(scene);
      stage.show();

//      
//    ObjectProperty<Integer> characterIsChosen = new SimpleObjectProperty<>();
//    final String PATH1 = "src/main/resources/characters/player";
//    final String PATH2 = "/idle/Idle_000.png";
//    final int NUMBER_OF_CHARACTERS = 4;
//    final int NUMBER_OF_FIGHTERS = 2;
//    List<Integer> fighters = new ArrayList<>();
//
//        List<Pair<String, Image>> list = new ArrayList<>();
//        String path;
//        
//        for(int i = 0; i < NUMBER_OF_CHARACTERS; i++) {
//            path = PATH1 + i + PATH2;
//            Image img;
//            try {
//                img = new Image(new FileInputStream(path));
//                list.add(new Pair<String, Image>("character " + i, img));
//            } catch (FileNotFoundException e1) {
//                System.out.println("Unexpected error: file " + path + " not found");
//                e1.printStackTrace();
//            }
//        }
//
//        characterIsChosen.addListener(e -> {
//            fighters.add(characterIsChosen.get());
//            System.out.println(characterIsChosen.get());
//            if(fighters.size() == NUMBER_OF_FIGHTERS) {
//                //TODO: go to game field
//            }
//        });
      
      MainMenuController c = new MainMenuController(new GameViewFactoryFX(root));
//      CharacterChooserController controller = new CharacterChooserController(new GameViewFactoryFX(root));
    }

    /**
     * 
     * @param args
     *                 unused
     */

    public static URL getFXMLURL(String fxmlFile) {
        return ClassLoader.getSystemResource("layouts/" + fxmlFile + ".fxml");
    }

    public static void main(final String[] args) {
        launch();
    }

}

