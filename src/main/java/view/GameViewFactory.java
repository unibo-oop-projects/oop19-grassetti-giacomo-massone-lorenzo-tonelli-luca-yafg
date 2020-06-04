package view;

import java.util.List;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.util.Pair;

public interface GameViewFactory<E> {

    public GameView<E> getMainMenu(List<Button> entries);
    
    public GameView<E> getGameField(final List<Sprite> sprites);

    public GameView<E> getCharacterChooser(final List<Pair<String, Image>> characters, Image choosen);
}
