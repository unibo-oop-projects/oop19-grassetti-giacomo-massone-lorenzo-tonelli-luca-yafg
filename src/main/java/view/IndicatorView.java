package view;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

public class IndicatorView {
    // create a progressbar 
    private Rectangle bar;
    
    public IndicatorView(int widht, int height, Paint color) {
        // TODO Auto-generated constructor stub
       this.bar = new Rectangle(200,50, color);
    }
    
    public Rectangle getBarRectangle() {
        return this.bar;
    }
}
