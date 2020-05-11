package view;

import javafx.scene.image.Image;
import javafx.util.Pair;

public class Sprite {

    private double x, y;
    private Image image;

    public Sprite(double x, double y, Image image) {
        this.x = x;
        this.y = y;
        this.image = image;
    }

    public void setImage(Image image) {
        this.image = image;
    }
    
    public void setCoordinates(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    public Pair<Double, Double> getCoordinates() {
        return new Pair<Double, Double>(this.x, this.y);
    }

    public Image getImage() {
        return this.image;
    }
}
