/**
 * This abstract {@link GameView} uses JavaFX Group as the root.
 * The update method needs to be implemented differently for every view.
 */
package view.gameview;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Group;

public abstract class AbstractGameViewFX implements GameView<Group> {

    /**
     * all the layouts needed for the game
     */
    public enum FxmlLayouts {
        MAIN_MENU,
        GAME_FIELD,
        CHARACTER_CHOOSER;

        public String toString() {
            return "layouts/" + this.name().toLowerCase() + ".fxml";
        }

        public Group getRoot() {
            try {
                return FXMLLoader.load(ClassLoader.getSystemResource(this.toString()));
            } catch (IOException e) {
                System.out.println("problem ecountered with " + this.toString());
                e.printStackTrace();
                return null;
            }
        }
    }

    private final Group root;

    public AbstractGameViewFX(FxmlLayouts layout) {
        this.root = layout.getRoot();
    }

    @Override
    abstract public void update();

    @Override
    public Group getRoot() {
        return this.root;
    }
    
}
