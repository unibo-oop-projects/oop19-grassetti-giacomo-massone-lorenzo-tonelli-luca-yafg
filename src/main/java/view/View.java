package view;

import javafx.scene.Scene;

public class View {

    private final Scene scene;

    public View(final Scene scene) {
        this.scene = scene;
    }

    /**
     * 
     * @param gmview
     * @throws Exception
     */
    public void updateView(final GameView gmview) throws Exception {
        this.scene.setRoot(gmview.getView());
    }
}
