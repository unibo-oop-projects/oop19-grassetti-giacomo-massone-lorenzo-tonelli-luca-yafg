package controller.attack;
/**
 * @author Giacomo Grassetti
 * @author Tonelli Luca
 */
import model.Character;
import model.MediaSound;
import model.MediaSound.Sounds;

public class CustomAttack implements Attack {

    private int customDamage;
    private Character c1;
    private Character c2;
    
    public CustomAttack(Character c1, Character c2,int customDamage) {
        this.c1 = c1;
        this.c2 = c2;
        this.customDamage=customDamage;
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
            MediaSound.Sounds.L_ATTACK.playMedia(Sounds.L_ATTACK);
            System.out.println("PERSONALIZED ATK \n");
            return this.customDamage;
        }
        return 0;
    }

}
