package view.gamefield;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;


public class IndicatorView {
    // create a progressbar 
    private Rectangle healthbar;
    private Rectangle furybar;
    
    public IndicatorView(double width, double heigh, Paint color, boolean player1) {
        if(player1) {
            
            this.healthbar = new Rectangle(width, heigh, color);
            this.furybar = new Rectangle(0, heigh, width, heigh);
            this.furybar.setFill(Color.BLUE);
        }else{
            this.healthbar = new Rectangle(application.Main.W-width, 0 ,100, heigh);
            this.healthbar.setFill(Color.RED);
            this.furybar = new Rectangle(application.Main.W-width, heigh ,0, heigh);
            this.furybar.setFill(Color.BLUE);
        }     
    }

    public Rectangle getHealthRectangle() {
        return this.healthbar;
    }
    
    public Rectangle getFuryRectangle() {
        return this.furybar;
    }
}
