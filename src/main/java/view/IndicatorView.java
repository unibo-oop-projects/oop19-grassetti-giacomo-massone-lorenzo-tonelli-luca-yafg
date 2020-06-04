package view;

import application.Main;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;


public class IndicatorView {
    // create a progressbar 
    private Rectangle healtbar;
    
    public IndicatorView(double width, double heigh, Paint color, boolean player1) {
        if(player1)
            this.healtbar = new Rectangle(width, heigh, color);
        else
            this.healtbar = new Rectangle(application.Main.W-width, 0 ,width, heigh);
            this.healtbar.setFill(Color.RED);
    }
   
    public Rectangle getHealtRectangle() {
        return this.healtbar;
    }
}
