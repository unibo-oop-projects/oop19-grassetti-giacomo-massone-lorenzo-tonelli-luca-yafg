/**
 * An implementation of {@link GameViewFactory} using JavaFX
 */

package view.factory;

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
import javafx.event.*;

import view.gamefield.Sprite;
import view.gameview.AbstractGameViewFX;
import view.gameview.GameView;
import view.gameview.AbstractGameViewFX.FxmlLayouts;

public class GameViewFactoryFX implements GameViewFactory<Group> {

    @Override
    public GameView<Group> getMainMenu(List<Pair<EventHandler<ActionEvent>, String>> entries) {
        class MainMenu extends AbstractGameViewFX {

            private final GridPane gp;

            public MainMenu() {
                super(FxmlLayouts.MAIN_MENU);
                this.gp = (GridPane) super.getRoot().lookup("game_menu_gridpane");
                this.update();
            }

            @Override
            public void update() {
                gp.getChildren().clear();
                entries.forEach(e -> {
                    Button b = new Button(e.getValue());
                    b.setOnAction(e.getKey());
                    gp.addRow(0, b);
                });
            }
            
        }
        return new MainMenu();
    }

    @Override
    public GameView<Group> getGameField(Sprite character1, Sprite character2, List<Sprite> backgroundSprites) {
        return new AbstractGameViewFX(FxmlLayouts.GAME_FIELD) {
            
            private final Canvas canvas = (Canvas) super.getRoot().lookup("game_field_canvas");
            private final GraphicsContext context = canvas.getGraphicsContext2D();

            @Override
            public void update() {
                backgroundSprites.forEach(s -> {
                    context.drawImage(s.getImage(), s.getX(), s.getY());
                });
                context.drawImage(character1.getImage(), character1.getX(), character1.getY());
                context.drawImage(character2.getImage(), character2.getX(), character2.getY());
            }
        };
    }

    public GameView<Group> getCharacterChooser(final List<Pair<String, Image>> characters, Image choosen) {
        class CharacterChoser extends AbstractGameViewFX {

            private  List<Pair<String, Image>> list;
            private Image choiche;
            private final GraphicsContext context = ((Canvas) super.getRoot().lookup("character_chooser_canvas")).
                    getGraphicsContext2D();
            private final VBox box = (VBox) super.getRoot().lookup("character_chooser_vbox");

            public CharacterChoser() {
                super(FxmlLayouts.CHARACTER_CHOOSER);
                this.list = characters;
                this.choiche = choosen;
                box.getChildren().addAll(this.list.stream().map(i -> new Button(i.getKey(), new ImageView(i.
                        getValue()))).collect(Collectors.toList()));
            }

            @Override
            public void update() {
                this.context.drawImage(choiche, 150, 150);
            }

        }

        return new CharacterChoser();
    }

}
