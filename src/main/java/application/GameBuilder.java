package application;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import controller.CharacterView;
import controller.Settings;
import controller.animations.AnimatedImage;
import controller.attack.AttackController;
import controller.player_controller.PlayerController;
import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import model.Character;
import model.Floor;

public final class GameBuilder {
    public static final double W = 1280, H = 800;
    public static final double SPAWN_DISTANCE=50; 
    
    private Stage stage;
    private Group root;
    private Scene scene;
    private Canvas canvas;
    private GraphicsContext gc;
    private Image background=null;
    private Floor floor=null;
    private Character player1=null;
    private Character player2=null;
    private long startNanoTime=0;

    
    
    public GameBuilder(Stage stage) {
        this.stage=stage;
        stage.setTitle("YAFG");
        this.root = new Group();
        this.scene = new Scene(root);
        stage.setScene(scene);
        this.canvas = new Canvas(W, H);
        this.root.getChildren().add(this.canvas);
        this.gc = canvas.getGraphicsContext2D();

      
    }
    
    public static GameBuilder newBuilder(Stage stage) {
        return new GameBuilder(stage);
    }
    
    
    public GameBuilder background(String path) {
        try {
            this.background = new Image(new FileInputStream(path));
        }catch(FileNotFoundException e){

        }catch(NullPointerException e){
            
        }
        return this;
    }
    
    public GameBuilder floor(String path) {
        try {
            this.floor=new Floor(path);
            this.floor.setWidth(W);
            this.floor.setHeight(floor.getImage().getHeight());
            this.floor.setY(H-floor.getImage().getHeight());
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return this;
    }
    
    public GameBuilder characters(final int id1, final int id2) {
        try {
            this.player1 = new Character("src/main/resources/characters/player2/idle/Idle_00"+id1+".png" ,true,id1);
            this.player1.setX(SPAWN_DISTANCE);
            this.player1.setY(Floor.FLOOR_LINE-this.player1.getImage().getHeight());
            root.getChildren().add(this.player1.getBar().getProgressBar().getHealthRectangle());
            root.getChildren().add(this.player1.getBar().getProgressBar().getFuryRectangle());
            this.player1.getBar().updateFury(0);
            
            this.player2 = new Character("src/main/resources/characters/player2/idle/Idle_00"+id2+".png" ,false,id2);
            this.player2.setX(W-SPAWN_DISTANCE);
            this.player2.setY(Floor.FLOOR_LINE-this.player2.getImage().getHeight());
            root.getChildren().add(this.player2.getBar().getProgressBar().getHealthRectangle());
            root.getChildren().add(this.player2.getBar().getProgressBar().getFuryRectangle());
            this.player2.getBar().updateFury(0);
            
            
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        
        return this;
        
    }
    
    public GameBuilder setAnimationTimer() {
        this.startNanoTime = System.nanoTime();
        return this;

    }
    
   
    
    
    
    public Game build() {

        return new Game(stage,root,scene,canvas,gc,background,floor,player1,player2,startNanoTime);
    }
    
}
