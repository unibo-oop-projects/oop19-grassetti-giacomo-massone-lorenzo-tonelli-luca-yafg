
/**
 * Represents an image intended to be drawn on a screen in a specific position.
 */

package view.gamefield;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Sprite {

    private double x, y, width, height;
    private Image image;
    private ImageView imageView;

    public Sprite(double x, double y, Image image) {
        this.x = x;
        this.y = y;
        this.image = image;
        this.imageView = new ImageView(image);
        this.height = imageView.getFitHeight();
        this.width = imageView.getFitWidth();
    }

    public double getWidth() {
        return width;
    }

    protected void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    protected void setHeight(double height) {
        this.height = height;
    }
    
    public double getImageWidth() {
        return this.image.getWidth();
    }

    public double getImageHeight() {
        return this.image.getHeight();
    }
    
    public void setX(double x) {
        this.imageView.setX(x);
    }

    public void setY(double y) {
        this.imageView.setY(y);
    }

    protected void setImage(Image image) {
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

    protected ImageView getImageView() {
        return this.imageView;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((image == null) ? 0 : image.hashCode());
        long temp;
        temp = Double.doubleToLongBits(x);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(y);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Sprite other = (Sprite) obj;
        if (image == null) {
            if (other.image != null)
                return false;
        } else if (!image.equals(other.image))
            return false;
        if (Double.doubleToLongBits(x) != Double.doubleToLongBits(other.x))
            return false;
        if (Double.doubleToLongBits(y) != Double.doubleToLongBits(other.y))
            return false;
        return true;
    }
    
}
