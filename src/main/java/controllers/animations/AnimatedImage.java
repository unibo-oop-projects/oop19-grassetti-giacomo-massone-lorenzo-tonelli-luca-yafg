package controllers.animations;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.List;
import javafx.scene.image.Image;

public class AnimatedImage {

    private List<Image> idle = new LinkedList<Image>();
    private List<Image> walk = new LinkedList<Image>();
    private double duration = 0.200;

    public AnimatedImage() throws FileNotFoundException {
        for (int i = 0; i < 10; i++) {
            String tmp = String.format("src/main/resources/characters/player1/idle/Idle__00%d.png", i);
            String tmp2 = String.format("src/main/resources/characters/player1/walking/Run__00%d.png", i);
            Image image = new Image(new FileInputStream(tmp));
            Image image2 = new Image(new FileInputStream(tmp2));
            this.idle.add(image);
            this.walk.add(image2);
            tmp = null;
        }
    }

    public Image getWalkingFrame(double time) {
        int index = (int) ((time % (walk.size() * duration)) / duration);
        System.out.println("Index: " + index);
        return walk.get(index);
    }
    
    public Image getIdleFrame(double time) {
        int index = (int) ((time % (idle.size() * duration)) / duration);
        System.out.println("Index: " + index);
        return idle.get(index);
    }
    

}
