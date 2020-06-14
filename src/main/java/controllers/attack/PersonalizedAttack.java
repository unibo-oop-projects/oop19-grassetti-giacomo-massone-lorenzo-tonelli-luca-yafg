package controllers.attack;

import model.Character;

public class PersonalizedAttack extends Attack{

    private int personalizedDamage;
    private Character c1;
    private Character c2;
    
    public PersonalizedAttack(Character c1, Character c2,int personalizedDamage) {
        this.c1 = c1;
        this.c2 = c2;
        this.personalizedDamage=personalizedDamage;
    }
    
    /**
     * The way the collision is detected depends on the type of the attack
     * @param s is the Settings class
     * @param c1 is the Character attacking
     * @param c2 is the other Character
     * @return 0 if the player doesn't manage to attack, else if returns the damage.
     */
    @Override
    public int hit() {
        if (!AttackController.collisionsControlerRight(c1, c2) || !AttackController.collisionsControlerLeft(c1, c2)) {
            System.out.println("PERSONALIZED ATK \n");
            return this.personalizedDamage;
        }
        return 0;
    }

}
