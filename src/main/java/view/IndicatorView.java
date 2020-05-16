package view;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.ProgressBar;

public class IndicatorView {
    // create a progressbar 
    private ProgressBar pb;
    private int capacity;
    
    public IndicatorView(int num) {
        // TODO Auto-generated constructor stub
        this.pb = new ProgressBar(); 
        this.capacity = num;
    }

    // action event 
    EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() { 
        public void handle(ActionEvent e) 
        { 
            // set progress to different level of progressbar 
            capacity += 10; 
            pb.setProgress(capacity); 
        } 

    };
    
    public EventHandler<ActionEvent> getEvent() {
        return event;
    }
    
    public ProgressBar getProgressBar() {
        return this.pb;
    }
}
