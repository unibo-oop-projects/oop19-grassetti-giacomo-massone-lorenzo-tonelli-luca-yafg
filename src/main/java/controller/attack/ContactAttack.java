package controller.attack;

import model.Character;

public class ContactAttack extends AttackDecorator{

    public ContactAttack(Character c1, Character c2) {
        super(c1, c2, Damage.CONTACT);
    }
    
    /**
     * The way the collision is detected depends on the type of the attack
     * @return 0 if the player doesn't manage to attack, else if returns the damage.
     */
    @Override
    public int hit() {
        if (!AttackController.collisionsControlerRight(c1, c2) || !AttackController.collisionsControlerLeft(c1, c2)) {
            return this.damage;
        }
        return 0;
    }

}
