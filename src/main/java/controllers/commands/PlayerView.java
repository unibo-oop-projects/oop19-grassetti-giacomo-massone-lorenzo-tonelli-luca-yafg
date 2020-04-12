package controllers.commands;

import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class PlayerView {

    private final Rectangle view ;

    public PlayerView(Player player, Color color) {
        this.view = new Rectangle(50, 50);
        view.setFill(color);
        view.xProperty().bind(player.xProperty());
        view.yProperty().bind(player.yProperty());
    }

    public Node getView() {
        return view ;
    }
}