package view;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;

public interface GameView {

    static enum FxmlLayouts {
        MAIN_MENU,
        GAME_FIELD;

        public String toString() {
            return "layouts/" + this.name().toLowerCase() + ".fxml";
        }

        public Node getNode() {
            try {
                return FXMLLoader.load(ClassLoader.getSystemResource(this.toString()));
            } catch (IOException e) {
                System.out.println(this.toString() + " doesn't exist");
                e.printStackTrace();
                return null;
            }
        }
    }

    void update();

    Group getView();
}
