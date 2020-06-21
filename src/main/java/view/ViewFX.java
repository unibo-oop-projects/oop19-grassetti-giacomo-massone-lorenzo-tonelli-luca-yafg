<<<<<<< HEAD
package view;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.factory.GameViewFactory;
import view.factory.GameViewFactoryFX;
import view.gameview.GameView;

public class ViewFX implements View<Group> {

    private final Stage stage;
    private Scene scene = null;
    private final GameViewFactoryFX factory = new GameViewFactoryFX();

    public ViewFX(Stage stage) {
        this.stage = stage;
    }

    @Override
    public void setView(GameView<Group> gameview) {
        if(this.scene == null) {
            scene = new Scene(gameview.getRoot());
            stage.setScene(scene);
        }
        else {
            scene.setRoot(gameview.getRoot());
        }
    }

    @Override
    public GameViewFactory<Group> getGameViewFactory() {
        return this.factory;
    }

}
=======
package view;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.factory.GameViewFactory;
import view.factory.GameViewFactoryFX;
import view.gameview.GameView;

public class ViewFX implements View<Group> {

    private final Stage stage;
    private Scene scene = null;
    private final GameViewFactoryFX factory = new GameViewFactoryFX();

    public ViewFX(Stage stage) {
        this.stage = stage;
    }

    @Override
    public void setView(GameView<Group> gameview) {
        if(this.scene == null) {
            scene = new Scene(gameview.getRoot());
            stage.setScene(scene);
        }
        else {
            scene.setRoot(gameview.getRoot());
        }
    }

    @Override
    public GameViewFactory<Group> getGameViewFactory() {
        return this.factory;
    }

}
>>>>>>> origin/refactoring
