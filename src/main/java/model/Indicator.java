package model;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ProgressBar;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import view.IndicatorView;

public class Indicator{

    public static final int MAX_CAPACITY = 100;
    public static final int MIN_CAPACITY = 0;
    
    public IndicatorView progressBar;
    private int currentCapacity;
    
    public Indicator(final int num, boolean player1) {
        this.currentCapacity=num;
        this.progressBar = new IndicatorView(100,30, Color.RED, player1);
    }
    
    public int getCapacity() {
        return this.currentCapacity;
    }
    
    public void setCapacity(int num) {
        this.currentCapacity = num;
    }
    
    public IndicatorView getBar() {
        return this.progressBar;
    }
    
    public void update(int damage) {
        this.currentCapacity -= damage;
        this.progressBar.getHealtRectangle().setWidth(this.currentCapacity);
    }

}
