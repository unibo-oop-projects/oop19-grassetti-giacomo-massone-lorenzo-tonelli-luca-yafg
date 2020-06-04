package view;

import java.util.List;
import java.util.stream.Collectors;

import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.image.ImageView;
import javafx.util.Pair;
import view.AbstractGameView.FxmlLayouts;

public class GameViewFactoryImpl implements GameViewFactory<Group> {

    public GameView<Group> getMainMenu(List<Button> entries) {
        return new AbstractGameView(FxmlLayouts.MAIN_MENU) {
            
            private final GridPane gp = (GridPane) super.getRoot().lookup("game_menu_gridpane");

            @Override
            public void update() {
                gp.getChildren().clear();
                entries.forEach(b -> gp.addRow(0, b));
            }
        };
    }

    public GameView<Group> getGameField(final List<Sprite> sprites) {
        return new AbstractGameView(FxmlLayouts.GAME_FIELD) {
            
            private final Canvas canvas = (Canvas) super.getRoot().lookup("game_field_canvas");
            private final GraphicsContext context = canvas.getGraphicsContext2D();

            @Override
            public void update() {
                sprites.forEach(s -> {
                    Pair<Double, Double> p = s.getCoordinates();
                    context.drawImage(s.getImage(), p.getKey(), p.getValue());
                });
            }
        };
    }

    public GameView<Group> getCharacterChooser(final List<Pair<String, Image>> characters, Image choosen) {
        class CharacterChoser extends AbstractGameView {

            private  List<Pair<String, Image>> list;
            private Image choiche;
            private final GraphicsContext context = ((Canvas) super.getRoot().lookup("character_chooser_canvas")).getGraphicsContext2D();
            private final VBox box = (VBox) super.getRoot().lookup("character_chooser_vbox");

            public CharacterChoser() {
                super(FxmlLayouts.CHARACTER_CHOOSER);
                this.list = characters;
                this.choiche = choosen;
                box.getChildren().addAll(this.list.stream().map(i -> new Button(i.getKey(), new ImageView(i.getValue()))).collect(Collectors.toList()));
            }

            @Override
            public void update() {
                this.context.drawImage(choiche, 150, 150);
            }

        }

        return new CharacterChoser();
    }

}
