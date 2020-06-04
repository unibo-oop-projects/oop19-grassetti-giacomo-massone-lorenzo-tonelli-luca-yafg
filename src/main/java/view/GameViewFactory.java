package view;

public interface GameViewFactory<E> {

    public GameView<E> getMainMenu(List<Button> entries);
    
    public GameView<E> getGameField(final List<Sprite> sprites);

    public GameView<E> getCharacterChooser(final List<Pair<String, Image>> characters, Image choosen);
}
