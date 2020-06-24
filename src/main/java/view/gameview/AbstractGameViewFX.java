/**
 * This abstract {@link GameView} uses JavaFX Group as the root.
 * The update method needs to be implemented differently for every view.
 */
package view.gameview;

import java.io.IOException;

import application.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;

public abstract class AbstractGameViewFX implements GameView {

    private FXMLLoader loader;

    public AbstractGameViewFX(ViewLayouts layout) {
        this.loader = new FXMLLoader(Main.getFXMLURL(layout.name().toLowerCase()));
    }

    public FXMLLoader getFXMLLoader() {
        return this.loader;
    }

    @Override
    public void update() { }
    
}
