package view;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;


public class IndicatorView {
    // create a progressbar 
    private Rectangle healtbar;
    private Rectangle furybar;
    //private Region bar;
    
    public IndicatorView(double width, double heigh, Paint color, boolean player1) {
        if(player1) {
            // this.bar = new Region();
            //this.bar.setStyle("-fx-background-color: red; -fx-border-style: solid; -fx-border-width: 5; -fx-border-color: black; -fx-min-width: 20; -fx-min-height:20; -fx-max-width:20; -fx-max-height: 20;");
            this.healtbar = new Rectangle(width, heigh, color);
            this.furybar = new Rectangle(0, heigh, width, heigh);
            this.furybar.setFill(Color.BLUE);
        }else{
            this.healtbar = new Rectangle(application.Main.W-width, 0 ,0, heigh);
            this.healtbar.setFill(Color.RED);
            this.furybar = new Rectangle(application.Main.W-width, heigh ,0, heigh);
            this.furybar.setFill(Color.BLUE);
        }     
    }

    public Rectangle getHealtRectangle() {
        return this.healtbar;
    }
    
    public Rectangle getFuryRectangle() {
        return this.furybar;
    }
}
