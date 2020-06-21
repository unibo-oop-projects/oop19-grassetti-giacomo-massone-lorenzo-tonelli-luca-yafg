<<<<<<< HEAD
/**
 * This abstract {@link GameView} uses JavaFX Group as the root.
 * The update method needs to be implemented differently for every view.
 */
package view.gameview;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Group;

public abstract class AbstractGameViewFX implements GameView<Group> {

    private final Group root;

    public AbstractGameViewFX(GameView.ViewLayouts layout) {
        this.root = this.getGroup(layout);
    }

    private String toString(ViewLayouts layout) {
        return "layouts/" + layout.name().toLowerCase() + ".fxml";
    }

    private Group getGroup(ViewLayouts layout) {
        try {
            return FXMLLoader.load(ClassLoader.getSystemResource(this.toString(layout)));
        } catch (IOException e) {
            System.out.println("problem ecountered with " + this.toString());
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Group getRoot() {
        return this.root;
    }
    
}
=======
/**
 * This abstract {@link GameView} uses JavaFX Group as the root.
 * The update method needs to be implemented differently for every view.
 */
package view.gameview;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Group;

public abstract class AbstractGameViewFX implements GameView<Group> {

    private final Group root;

    public AbstractGameViewFX(GameView.ViewLayouts layout) {
        this.root = this.getGroup(layout);
    }

    private String toString(ViewLayouts layout) {
        return "layouts/" + layout.name().toLowerCase() + ".fxml";
    }

    private Group getGroup(ViewLayouts layout) {
        try {
            return FXMLLoader.load(ClassLoader.getSystemResource(this.toString(layout)));
        } catch (IOException e) {
            System.out.println("problem ecountered with " + this.toString());
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Group getRoot() {
        return this.root;
    }
    
}
>>>>>>> origin/refactoring
