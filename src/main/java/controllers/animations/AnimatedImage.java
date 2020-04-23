package controllers.animations;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.List;
import javafx.scene.image.Image;

public class AnimatedImage {
    
    private List<Image> frames = new LinkedList<Image>();
    private double duration;
    
    public AnimatedImage(double duration) throws FileNotFoundException {
        this.duration = duration;
        for (int i = 1; i < 7; i++) {
            String tmp = String.format("src/main/resources/characters/player1/walk_%d.png", i);
            System.out.print(tmp + "\n");
            Image image = new Image(new FileInputStream(tmp));
            this.frames.add(image);
            tmp = null;
        }
    }
    
    public Image getFrame(double time)
    {
        int index = (int)((time % (frames.size() * duration)) / duration);
        return frames.get(index);
    }

}
