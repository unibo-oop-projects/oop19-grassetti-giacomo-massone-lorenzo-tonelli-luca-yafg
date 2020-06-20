package controller.attack;

import model.Character;

public class StrongAttack extends AttackDecorator {

    private int specialDamage = 15;
	
	public StrongAttack(Character c1, Character c2) {
	    super(c1,c2);
    }
	
	/**
     * the type of move must be implemented differently for every move and character ( theoretically... )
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
