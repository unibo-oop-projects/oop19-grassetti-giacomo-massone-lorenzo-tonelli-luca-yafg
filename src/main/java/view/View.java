package view;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;

public class View {

    private final Scene scene;

//
//    public enum GameViews {
//        
//    }

    public View(final Scene scene) {
        this.scene = scene;
    }

    /**
     * 
     * @param gmview
     * @throws Exception
     */
    public void updateView(final GameView gmview) throws Exception {
        this.scene.setRoot(gmview.getParent());
    }
}
