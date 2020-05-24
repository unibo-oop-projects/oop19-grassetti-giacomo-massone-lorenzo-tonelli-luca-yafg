/**
 * A class that represents an AttackController to manage the different types of attack
 * and make it simpler to call them
 * @author Lorenzo Massone
 */
package controllers.attack;

import controllers.update.Settings;
import model.Character;

public class AttackController {
    
    private LightAttack la;
    private StrongAttack sa;
    private SpecialMove sm;
    
    public enum Attack {
        Light, Strong, Special
    }
    
    /**
     * The constructor of the AttackController. There should be an AttackController for each players
     * @param c1 is the Character who attacks
     * @param c2 is the Character who receives the attack
     * @param s is the Settings of the current match
     */
    public AttackController(Character c1, Character c2, Settings s) {
        this.la = new LightAttack(c1, c2, s);
        this.sa = new StrongAttack(c1, c2, s);
        this.sm = new SpecialMove(c1, c2, s);
    }
    
    /**
     * A method to manage the different types of attack by using an enum
     * @param type is the type of attack that has to be called
     * @return the damage of the attack
     */
    public int attack(Attack type) {
        switch (type) {
        case Light:
            return this.la.hit();
        case Strong:
            return this.sa.hit();
        case Special:
            return this.sm.hit();
        default:
            break;
        }
        return 0;
    }
    
    
}
