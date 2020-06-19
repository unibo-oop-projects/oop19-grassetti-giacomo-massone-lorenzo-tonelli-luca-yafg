package view;

import javafx.scene.Group;
import javafx.scene.Scene;
import view.factory.GameViewFactory;
import view.factory.GameViewFactoryFX;
import view.gameview.GameView;

public class ViewFX implements View<Group> {

    private final Scene scene;
    private final GameViewFactoryFX factory = new GameViewFactoryFX();

    public ViewFX(Scene scene) {
        this.scene = scene;
    }

    @Override
    public void setView(GameView<Group> gameview) {
        scene.setRoot(gameview.getRoot());
    }

    @Override
    public GameViewFactory<Group> getGameViewFactory() {
        return this.factory;
    }

}
