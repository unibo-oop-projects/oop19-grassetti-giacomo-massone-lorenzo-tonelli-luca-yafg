package view;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;


public class IndicatorView {
    // create a progressbar 
    private Rectangle healtbar;
    private int capacity=100;
    
    public IndicatorView(int width, int heigh, Paint color) {
        this.healtbar = new Rectangle(100,30, color);
    }
   
    public Rectangle getHealtRectangle() {
        return this.healtbar;
    }
}
