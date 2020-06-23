package application;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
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
    private boolean integrity=true;
    
    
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
            this.background = new Image(new FileInputStream("src/main/resources/background/"+path+"/background.png"));
        }catch(FileNotFoundException e){
            this.integrity=false;
        }catch(NullPointerException e){
            this.integrity=false;
        }
        return this;
    }
    
    public GameBuilder floor(String path) {
        try {
            Image imgFloor=new Image(new FileInputStream("src/main/resources/background/"+path+"/floor.png"));
            this.floor=new Floor(imgFloor);
            this.floor.setWidth(W);
            this.floor.setHeight(floor.getImage().getHeight());
            this.floor.setY(H-floor.getImage().getHeight());
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            this.integrity=false;
            e.printStackTrace();
        }catch(NullPointerException e){
            this.integrity=false;
        }
        return this;
    }
    
    public GameBuilder characters(final List <Integer> li) {
        int index=0;
        try {
            FileInputStream fi=new FileInputStream("src/main/resources/characters/player"+li.get(index)+"/idle/Idle_000.png");
            Image img1=new Image(fi);
            this.player1 = new Character( img1,true,li.get(index));
            this.player1.setX(SPAWN_DISTANCE);
            this.player1.setY(Floor.FLOOR_LINE-this.player1.getImageHeight());
            root.getChildren().add(this.player1.getBar().getProgressBar().getHealthRectangle());
            root.getChildren().add(this.player1.getBar().getProgressBar().getFuryRectangle());
            this.player1.getBar().updateFury(0);
            
            index ++;
            fi=new FileInputStream("src/main/resources/characters/player"+li.get(index)+"/idle/Idle_000.png");
            Image img2=new Image(fi);
            this.player2 = new Character(img2 ,false,li.get(index));
            this.player2.setX(W-SPAWN_DISTANCE);
            this.player2.setY(Floor.FLOOR_LINE-this.player2.getImageHeight());
            root.getChildren().add(this.player2.getBar().getProgressBar().getHealthRectangle());
            root.getChildren().add(this.player2.getBar().getProgressBar().getFuryRectangle());
            this.player2.getBar().updateFury(0);
            
            
        } catch (FileNotFoundException e) {
            this.integrity=false;
        }catch(NullPointerException e){
            this.integrity=false;
        }
        
        return this;
        
    }
    
    public GameBuilder setAnimationTimer() {
        this.startNanoTime = System.nanoTime();
        return this;

    }
    
   
    
    
    
    public Game build() {
        if(this.integrity) {
            return new Game(stage,root,scene,canvas,gc,background,floor,player1,player2,startNanoTime);
        }
        return null;
    }
    
}
