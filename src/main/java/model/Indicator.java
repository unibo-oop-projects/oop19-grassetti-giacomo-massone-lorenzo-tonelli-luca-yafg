package model;

import javafx.scene.paint.Color;
import view.gamefield.IndicatorView;

public class Indicator{

    public static final int MAX_CAPACITY = 100;
    public static final int MIN_CAPACITY = 0;
    
    public IndicatorView progressBar;
    private int currentHealthCapacity;
    private int currentFuryCapacity;
    
    public Indicator(final int num, boolean player1) {
        this.currentHealthCapacity = 100;
        this.currentFuryCapacity = 0;
        this.progressBar = new IndicatorView(100,30, Color.RED, player1);
    }
    
    public int getHealthCapacity() {
        return this.currentHealthCapacity;
    }
    
    public int getFuryCapacity() {
        return this.currentFuryCapacity;
    }
    
    public void setHealthCapacity(int num) {
        this.currentHealthCapacity = num;
    }
    
    public void increaseHealth(int num) {
        if(this.currentHealthCapacity + num >= 100) {
            this.currentHealthCapacity = 100;
            return;
        }
        this.currentHealthCapacity += num; 
        this.progressBar.getHealthRectangle().setWidth(this.currentHealthCapacity);
    }
    
    public void setFuryCapacity(int num) {
        this.currentFuryCapacity += num;
    }
    
    public void resetFury() {
        this.currentFuryCapacity = 0;
    }
    
    public IndicatorView getProgressBar() {
        return this.progressBar;
    }
    
    public boolean updateHealth(int damage) {
        if(this.currentHealthCapacity <= 0)
            return true;
        this.currentHealthCapacity -= damage;
        this.progressBar.getHealthRectangle().setWidth(this.currentHealthCapacity);
        return false;
    }
    
    public void updateFury(int num) {
        if(this.currentFuryCapacity < 100) {
            this.currentFuryCapacity += num;
            this.progressBar.getFuryRectangle().setWidth(this.currentFuryCapacity);
        }
    }
    

}
