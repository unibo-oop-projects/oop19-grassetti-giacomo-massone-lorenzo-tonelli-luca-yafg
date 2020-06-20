package controller.attack;

import model.Character;

public class CustomAttack extends AttackDecorator{

    private int customDamage;
    
    public CustomAttack(Character c1, Character c2,int customDamage) {
        super(c1,c2);
        this.customDamage=customDamage;
    }
    
    /**
     * The way the collision is detected depends on the type of the attack
     * @return 0 if the player doesn't manage to attack, else if returns the damage.
     */
    @Override
    public int hit() {
        if (!AttackController.collisionsControlerRight(c1, c2) || !AttackController.collisionsControlerLeft(c1, c2)) {
            return this.customDamage;
        }
        return 0;
    }

}
