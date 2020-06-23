/**
 * This interface represent a factory which provides all the views needed for the game.
 */
package view.factory;

import java.util.List;

import javafx.beans.property.ObjectProperty;
import javafx.collections.ObservableMap;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import javafx.util.Pair;
import view.gamefield.Sprite;
//import view.gamefield.Sprite;
import view.gameview.GameView;

public interface GameViewFactory {

    public GameView getMainMenu(ObservableMap<String, Runnable> entries);

//    public GameView<T> getGameField(int fieldHight, int fieldWidth, Sprite character1, Sprite character2, final
//            Sprite background, final Sprite floor, List<Rectangle> bars);

    public GameView getCharacterChooser(final List<Pair<String, Image>>  characters, ObjectProperty<Integer> chosen);
}
