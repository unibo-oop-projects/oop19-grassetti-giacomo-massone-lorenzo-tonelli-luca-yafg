package view;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.util.Pair;

public class GameViewFactoryImpl {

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
                System.out.println("problem ecountered with " + this.toString());
                e.printStackTrace();
                return null;
            }
        }
    }

    public GameMenu getMainMenu(final List<String> entries) {
        return new GameMenu() {

            private List<Button> list = entries.stream().map(s -> new Button(s)).collect(Collectors.toList());
            private final Group root = (Group) FxmlLayouts.MAIN_MENU.getNode();

            @Override
            public void update() {
                GridPane gp = (GridPane) root.lookup("main_menu_gridpane");
                gp.getChildren().clear();
                this.list.forEach(b -> gp.addColumn(0, b));
            }

            @Override
            public Group getView() {
                return this.root;
            }

            @Override
            public void setMenuEntries(List<String> entries) {
                this.list = entries.stream().map(s -> new Button(s)).collect(Collectors.toList());
            }

            @Override
            public List<Button> getButtonList() {
                return this.list;
            }
            
        };
    }

    public GameCanvas getGameField(final List<Sprite> sprites) {
        return new GameCanvas() {

            private List<Sprite> list = sprites;
            private final Group root = (Group) FxmlLayouts.GAME_FIELD.getNode();
            private final GraphicsContext context = ((Canvas) root.lookup("game_field_canvas")).getGraphicsContext2D();

            @Override
            public void update() {
                this.list.forEach(sp -> {
                    Pair<Double,Double> p = sp.getCoordinates();
                    this.context.drawImage(sp.getImage(), p.getKey(), p.getValue());
                });
            }

            @Override
            public Group getView() {
                return this.root;
            }

            @Override
            public void setGraphicElements(final List<Sprite> sprites) {
                this.list = sprites;
            }
            
        };
    }
}
