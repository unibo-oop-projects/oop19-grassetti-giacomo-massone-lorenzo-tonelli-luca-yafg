<<<<<<< HEAD
/**
 * An implementation of {@link GameViewFactory} using JavaFX
 */

package view.factory;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.util.Pair;
import javafx.beans.property.ObjectProperty;
import javafx.collections.MapChangeListener;
import javafx.collections.ObservableMap;
import javafx.event.*;

//import view.gamefield.Sprite;
import view.gameview.AbstractGameViewFX;
import view.gameview.GameView;

public class GameViewFactoryFX implements GameViewFactory<Group> {

    @Override
    public GameView<Group> getMainMenu(ObservableMap<String, Runnable> entries) {
        class MainMenu extends AbstractGameViewFX {

            private final GridPane gp = (GridPane) super.getRoot().lookup("game_menu_gridpane");

            public MainMenu() {
                super(GameView.ViewLayouts.MAIN_MENU);
                entries.addListener((MapChangeListener.Change<? extends String, ? extends Runnable> change) -> {
                    this.updateGridPane();
                });
            }

            private void updateGridPane() {
                gp.getChildren().clear();
                entries.forEach((s, r) -> {
                    Button b = new Button(s);
                    b.setOnAction(e -> r.run());
                    gp.addRow(0, b);
                });
            }

        }
        return new MainMenu();
    }

//    @Override
//    public GameView<Group> getGameField(Sprite character1, Sprite character2, final
//            Sprite background, final Sprite floor) {
//        
//        class GameField extends AbstractGameViewFX {
//            
//            private final Canvas canvas = (Canvas) super.getRoot().lookup("game_field_canvas");
//            private final GraphicsContext context = canvas.getGraphicsContext2D();
//
//            public GameField() {
//                super(GameView.ViewLayouts.GAME_FIELD);
//                
//            }
//
//            private void drawField() {
//                context.drawImage(background.getImage(), background.getX(), background.getY());
//                context.drawImage(floor.getImage(), floor.getX(), floor.getY());
//                context.drawImage(character1.getImage(), character1.getX(), character1.getY());
//                context.drawImage(character2.getImage(), character2.getX(), character2.getY());
//            }
//        }
//        return new GameField();
//    }

    @Override
    public GameView<Group> getCharacterChooser(final List<Pair<String, Image>>  characters, ObjectProperty<Integer> chosen) {
        class CharacterChooser extends AbstractGameViewFX {

            private final GraphicsContext context = ((Canvas) super.getRoot().lookup("character_chooser_canvas")).
                    getGraphicsContext2D();
            private final VBox vbox = (VBox) super.getRoot().lookup("character_chooser_vbox");
            private Button decisionButton = (Button) super.getRoot().lookup("character_chooser_button");

            private List<Button> btList = characters.stream().map(i -> new Button(i.getKey(), new ImageView(i.getValue()))).collect(Collectors.toList());
            private Optional<Button> choiche = Optional.empty();

            public CharacterChooser() {
                super(GameView.ViewLayouts.CHARACTER_CHOOSER);

                btList.forEach(bt -> {
                    EventHandler<MouseEvent> eh = e -> {
                        if(!choiche.isEmpty()) {
                            this.choiche.get().setDisable(false);
                        }
                        this.choiche = Optional.of(bt);
                        bt.setDisable(true);
                        context.drawImage(characters.get(getChosen(bt)).getValue(), 50, 50);
                        this.decisionButton.setDisable(false);
                    };
                    bt.addEventHandler(MouseEvent.MOUSE_CLICKED, eh);
                });
                vbox.getChildren().addAll(this.btList);

                //
                EventHandler<MouseEvent> eh = e -> {
                    this.decisionButton.setDisable(true);
                    chosen.set(this.getChosen(this.choiche.get()));
                };
                this.decisionButton.addEventHandler(MouseEvent.MOUSE_CLICKED, eh);
                this.decisionButton.setDisable(true);
            }

            private Integer getChosen(Button player) {
                return Integer.parseInt(player.getText().split(" ")[1]);
            }

        }
        return new CharacterChooser();
    }

}
=======
/**
 * An implementation of {@link GameViewFactory} using JavaFX
 */

package view.factory;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.util.Pair;
import javafx.beans.property.ObjectProperty;
import javafx.collections.MapChangeListener;
import javafx.collections.ObservableMap;
import javafx.event.*;

//import view.gamefield.Sprite;
import view.gameview.AbstractGameViewFX;
import view.gameview.GameView;

public class GameViewFactoryFX implements GameViewFactory<Group> {

    @Override
    public GameView<Group> getMainMenu(ObservableMap<String, Runnable> entries) {
        class MainMenu extends AbstractGameViewFX {

            private final GridPane gp = (GridPane) super.getRoot().lookup("game_menu_gridpane");

            public MainMenu() {
                super(GameView.ViewLayouts.MAIN_MENU);
                entries.addListener((MapChangeListener.Change<? extends String, ? extends Runnable> change) -> {
                    this.updateGridPane();
                });
            }

            private void updateGridPane() {
                gp.getChildren().clear();
                entries.forEach((s, r) -> {
                    Button b = new Button(s);
                    b.setOnAction(e -> r.run());
                    gp.addRow(0, b);
                });
            }

        }
        return new MainMenu();
    }

//    @Override
//    public GameView<Group> getGameField(Sprite character1, Sprite character2, final
//            Sprite background, final Sprite floor) {
//        
//        class GameField extends AbstractGameViewFX {
//            
//            private final Canvas canvas = (Canvas) super.getRoot().lookup("game_field_canvas");
//            private final GraphicsContext context = canvas.getGraphicsContext2D();
//
//            public GameField() {
//                super(GameView.ViewLayouts.GAME_FIELD);
//                
//            }
//
//            private void drawField() {
//                context.drawImage(background.getImage(), background.getX(), background.getY());
//                context.drawImage(floor.getImage(), floor.getX(), floor.getY());
//                context.drawImage(character1.getImage(), character1.getX(), character1.getY());
//                context.drawImage(character2.getImage(), character2.getX(), character2.getY());
//            }
//        }
//        return new GameField();
//    }

    @Override
    public GameView<Group> getCharacterChooser(final List<Pair<String, Image>>  characters, ObjectProperty<Integer> chosen) {
        class CharacterChooser extends AbstractGameViewFX {

            private final GraphicsContext context = ((Canvas) super.getRoot().lookup("character_chooser_canvas")).
                    getGraphicsContext2D();
            private final VBox vbox = (VBox) super.getRoot().lookup("character_chooser_vbox");
            private Button decisionButton = (Button) super.getRoot().lookup("character_chooser_button");

            private List<Button> btList = characters.stream().map(i -> new Button(i.getKey(), new ImageView(i.getValue()))).collect(Collectors.toList());
            private Optional<Button> choiche = Optional.empty();

            public CharacterChooser() {
                super(GameView.ViewLayouts.CHARACTER_CHOOSER);

                btList.forEach(bt -> {
                    EventHandler<MouseEvent> eh = e -> {
                        if(!choiche.isEmpty()) {
                            this.choiche.get().setDisable(false);
                        }
                        this.choiche = Optional.of(bt);
                        bt.setDisable(true);
                        context.drawImage(characters.get(getChosen(bt)).getValue(), 50, 50);
                        this.decisionButton.setDisable(false);
                    };
                    bt.addEventHandler(MouseEvent.MOUSE_CLICKED, eh);
                });
                vbox.getChildren().addAll(this.btList);

                //
                EventHandler<MouseEvent> eh = e -> {
                    this.decisionButton.setDisable(true);
                    chosen.set(this.getChosen(this.choiche.get()));
                };
                this.decisionButton.addEventHandler(MouseEvent.MOUSE_CLICKED, eh);
                this.decisionButton.setDisable(true);
            }

            private Integer getChosen(Button player) {
                return Integer.parseInt(player.getText().split(" ")[1]);
            }

        }
        return new CharacterChooser();
    }

}
>>>>>>> origin/refactoring
