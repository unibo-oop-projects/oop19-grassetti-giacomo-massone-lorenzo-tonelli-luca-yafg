/**
 * This interface represent a factory which provides all the views needed for the game.
 */
package view.factory;

import java.util.List;

import javafx.event.*;
import javafx.scene.image.Image;
import javafx.util.Pair;
import view.gamefield.Sprite;
import view.gameview.GameView;

public interface GameViewFactory<E> {

    /** This view represents the main menu of the game. The menu should be loaded whit entries like "New Game",
     * "Options", "Credits" etc. If the entries list is updated, the GameView should be updated too.
     * @param entries   the entries of the menu. 
     * @return a GameView containing the game main menu
     */
    public GameView<E> getMainMenu(List<Pair<EventHandler<ActionEvent>, String>> entries);

    /**
     * This view represents the game battlefield. To see the game progress update the GameView.
     * @param character1    the Sprite containing the image of the character played by the first player
     * @param character2    the Sprite containing the image of the character played by the second player
     * @param backgroundSprites   this List contains all the Sprite objects that will be displayed in the background.
     * @return a  GameView containing the game battlefield
     */
    public GameView<E> getGameField(Sprite character1, Sprite character2, final List<Sprite> backgroundSprites);

    /**
     * This view contains the menu where the players will choose their characters.
     * @param characters
     * @param choosen
     * @return
     */
    public GameView<E> getCharacterChooser(final List<Pair<String, Image>> characters, Image choosen);
}
