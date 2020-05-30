/**
 * A class that represents an AttackController to manage the different types of attack
 * and make it simpler to call them
 * @author Lorenzo Massone
 * @author Luca Tonelli
 */
package controllers.attack;

import controllers.update.Settings;
import model.Character;

public class AttackController {
    
    private final static int CLOSE_COLLISION=125;
    private final static int FAR_COLLISION=250;
    private LightAttack la;
    private StrongAttack sa;
    private SpecialMove sm;
    private static Settings s;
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
        this.la = new LightAttack(c1, c2);
        this.sa = new StrongAttack(c1, c2);
        this.sm = new SpecialMove(c1, c2);
        AttackController.s = s;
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
            this.sm.getService().cancel();
            this.sm.getService().restart();
            
        default:
            break;
        }
        return 0;
    }
    
    /**
     * A method to check the collision of the character on the right side
     * @param c1 is the character that attacks
     * @param c2 is the character who receives the attack
     * @return false if the characters collide, otherwise it returns true
     */
    public static boolean collisionsControlerRight(final Character c1, final Character c2) {
        if(s.determinateFirstCharacterPosition(c1.getX(), c2.getX())) {
            if(c1.getX()+c1.getWidth()-CLOSE_COLLISION>c2.getX() && s.collisionsControlerJump(c1, c2) && s.collisionsControlerUnder(c1, c2)) {
                return false;
            }
            return true;
        }
        return true;
    }
    
    /**
     * A method to check the collision of the character on the left side
     * @param c1 is the character that attacks
     * @param c2 is the character who receives the attack
     * @return false if the characters collide, otherwise it returns true
     */
    public static boolean collisionsControlerLeft(final Character c1, final Character c2) {
        if(s.determinateFirstCharacterPosition(c2.getX(), c1.getX())) {
            if(c1.getX()+CLOSE_COLLISION<c2.getX()+c2.getWidth() && s.collisionsControlerJump(c1, c2) && s.collisionsControlerUnder(c1, c2)) {
                return false;
            }
            return true;
        }
        return true;
    }
    
    
}
