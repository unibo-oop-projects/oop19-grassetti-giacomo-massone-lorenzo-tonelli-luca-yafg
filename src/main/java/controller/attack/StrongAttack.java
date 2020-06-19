package controllers.attack;

import model.Character;

public class StrongAttack extends Attack {

    private int specialDamage = 15;
    private Character c1;
    private Character c2;
	
	public StrongAttack(Character c1, Character c2) {
        this.c1 = c1;
        this.c2 = c2;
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
	    if (!AttackController.collisionsControlerLeft(c1, c2) || !AttackController.collisionsControlerRight(c1, c2)) {
            System.out.println("Hit Strong! ");
            System.out.println("Fury: " + this.c1.getBar().getFuryCapacity());
            c2.getBar().updateHealth(this.specialDamage);
            c1.getBar().updateFury(5);
            c2.getBar().updateFury(10);
            return specialDamage;
        }
        return 0;
    }
}
