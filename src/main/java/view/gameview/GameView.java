/**
 * This interface represents the base view of the game. 
 */
package view.gameview;

public interface GameView<E> {

    void update();
    
    /**
     * @return the object containing all the graphical elements that need to be displayed (the root).
     */
    E getRoot();
}
