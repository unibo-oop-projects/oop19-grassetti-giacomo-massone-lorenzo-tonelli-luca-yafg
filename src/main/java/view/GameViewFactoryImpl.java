package view;

import java.io.IOException;
import java.util.List;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;

public class GameViewFactoryImpl {

    private enum FxmlLayouts {
        GAME_MENU;

        public String toString() {
            return "layouts/" + this.name().toLowerCase() + ".fxml";
        }

        public Node getNode() {
            try {
                return FXMLLoader.load(ClassLoader.getSystemResource(this.toString()));
            } catch (IOException e) {
                System.out.println(this.toString() + "doesn't exist");
                e.printStackTrace();
                return null;
            }
        }
    }

    public GameView GameMenu(final List<Button> list) {
        Parent p = (Parent) FxmlLayouts.GAME_MENU.getNode();
        p.get
    }
}
