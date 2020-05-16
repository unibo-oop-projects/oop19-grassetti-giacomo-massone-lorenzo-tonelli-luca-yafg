package controllers.attack;

import controllers.update.Settings;
import model.Character;

public class SpecialMove extends AttackCommand {

    private int specialDamage = 15;
    private Character c1;
    private Character c2;
    private Settings s;
    
    public SpecialMove(Character c1, Character c2, Settings s) {
        this.c1 = c1;
        this.c2 = c2;
        this.s = s;
    }
    
    /**
     * the type of move must be implemented differently for every move and character ( theoretically... )
     * @param s is the Settings class
     * @param c1 is the Character attacking
     * @param c2 is the other Character
     * @return 0 if the player doesn't manage to attack, else if returns the damage.
     */

    @Override
    public int hit() {
        if (s.collisionsControlerLeft(c1, c2) || s.collisionsControlerRight(c1, c2)) {
            System.out.println("Hit! ");
            return specialDamage;
        }
        return 0;
    }
}
