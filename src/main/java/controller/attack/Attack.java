/**
 * An abstract class representing attack commands. It must be implemented by each character for 
 * the different types of moves he can do
 * @author Lorenzo Massone
 * @version 2.0
 */
package controller.attack;

public interface Attack {
	
    /**
     * the type of move must be implemented differently for every move and character ( theoretically... )
     * @return 0 if the player doesn't manage to attack, else if returns the damage.
     */
	public abstract int hit();
	
}
