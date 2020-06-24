package controller.attack;

/**
 * @author Lorenzo Massone
 * @author Giacomo Grassetti
 */
import javafx.scene.paint.Color;
import model.Character;
import model.MediaSound;
import model.MediaSound.Sounds;

public class LightAttack extends AttackDecorator {

    public LightAttack(final Character c1, final Character c2) {
        super(c1, c2, Damage.LIGHT);
    }

    /**
     * The way the collision is detected depends on the type of the attack.
     * 
     * @return 0 if the player doesn't manage to attack, else if returns the damage.
     */
    @Override
    public int hit() {
        if (!AttackController.collisionsControlerRight(c1, c2) || !AttackController.collisionsControlerLeft(c1, c2)) {
            MediaSound.Sounds.L_HIT.playSound(Sounds.L_HIT);
            c2.getBar().updateHealth(this.damage);
            c1.getBar().updateFury(10);
            c2.getBar().updateFury(15);
            if (c1.getBar().getFuryCapacity() >= 100) {
                c1.getBar().getProgressBar().getFuryRectangle().setFill(Color.DARKORANGE);
            } else if (c2.getBar().getFuryCapacity() >= 100) {
                c2.getBar().getProgressBar().getFuryRectangle().setFill(Color.DARKORANGE);
            }
            return this.damage;
        }
        return 0;
    }

}
