/**
 * Represents an image intended to be drawn on a screen in a specific position.
 */

package view.gamefield;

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

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setImage(Image image) {
        this.image = image;
    }
    
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Image getImage() {
        return this.image;
    }
}
