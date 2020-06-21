<<<<<<< HEAD
/**
 * This interface represents the base view of the game. 
 */
package view.gameview;

public interface GameView<E> {

    /**
     * all the layouts needed for the game
     */
    enum ViewLayouts {
        MAIN_MENU,
        CHARACTER_CHOOSER,
        GAME_FIELD;
    }

    /**
     * @return the object containing all the graphical elements that need to be displayed (the root).
     */
    E getRoot();
}
=======
/**
 * This interface represents the base view of the game. 
 */
package view.gameview;

public interface GameView<E> {

    /**
     * all the layouts needed for the game
     */
    enum ViewLayouts {
        MAIN_MENU,
        CHARACTER_CHOOSER,
        GAME_FIELD;
    }

    /**
     * @return the object containing all the graphical elements that need to be displayed (the root).
     */
    E getRoot();
}
>>>>>>> origin/refactoring
