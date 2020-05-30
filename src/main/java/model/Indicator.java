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
    
    public Indicator(final int num) {
        this.currentCapacity=num;
        this.progressBar = new IndicatorView(200,30, Color.RED);
    }
    
    public int getCapacity() {
        return this.currentCapacity;
    }
    
    public Rectangle getProgressBar() {
        return this.progressBar.getHealtRectangle();
    }
    
    private void setCapacity(int num) {
        this.currentCapacity = num;
    }
    
    public void updateAfterAttack(){
        this.currentCapacity -= 20;
    }
    
    public void update(int num, boolean type){
        if(type){
            this.setCapacity(num);
        }else {
            int temp = this.currentCapacity+num;
            if(temp>100)
                return;
            else
                this.currentCapacity += num;
               // this.progressBar.setProgress(0.1);
        }
    }
    /*
    // action event 
    EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() { 
        public void handle(ActionEvent e) 
        { 
            // set progress to different level of progressbar 
            System.out.print("sakjdbhaosnda");
            currentCapacity += 10;
            progressBar.setProgress(currentCapacity/100); 
        } 
    };
    
    public EventHandler<ActionEvent> getEvent() {
        return event;
    }*/
    
    
    public void refresh() {
        progressBar.getHealtRectangle().setWidth(currentCapacity);
    }
}
