package model;

import javafx.scene.paint.Color;
import view.IndicatorView;

public class Indicator {

    public static final int MAX_CAPACITY = 100;
    public static final int MIN_CAPACITY = 0;
    
    private int currentCapacity;
    private IndicatorView bar;
    
    public Indicator(final int num) {
        this.currentCapacity = num;
        this.bar = new IndicatorView(200, 30, Color.RED);
    }
    
    public int getCapacity() {
        return this.currentCapacity;
    }
    
    public void setCapacity(int num) {
        this.currentCapacity = num;
    }
    
    public IndicatorView getBar() {
        return this.bar;
    }
    
    public void update() {
        this.currentCapacity -= 20;
        this.bar.getBarRectangle().setWidth(this.currentCapacity);
    }

}
