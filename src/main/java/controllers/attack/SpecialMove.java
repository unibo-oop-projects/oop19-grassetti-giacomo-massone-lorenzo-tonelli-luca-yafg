package controllers.attack;

public class SpecialMove extends AttackCommand {

    private int specialDamage = 15;
    
    /**
     * Triggers the attack:
     * @return 0 if the player doesn't manage to attack, else if returns the damage.
     */
    @Override
    public int hit() {
        return specialDamage;
    }

}
