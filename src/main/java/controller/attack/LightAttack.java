package controller.attack;

import javafx.scene.paint.Color;
import model.Character;

public class LightAttack extends AttackDecorator {

	private int lightDamage = 5;
	
	public LightAttack(Character c1, Character c2) {
	    super(c1,c2, Damage.LIGHT);
	}
	
	/**
     * The way the collision is detected depends on the type of the attack
     * @return 0 if the player doesn't manage to attack, else if returns the damage.
     */
	@Override
	public int hit() {
	    if (!AttackController.collisionsControlerRight(c1, c2) || !AttackController.collisionsControlerLeft(c1, c2)) {
	        System.out.println("LIGHT ATK \n");
	        c2.getBar().updateHealth(this.lightDamage);
	        c1.getBar().updateFury(5);
	        c2.getBar().updateFury(10);
	        if(c1.getBar().getFuryCapacity() >= 100) {
	            c1.getBar().getProgressBar().getFuryRectangle().setFill(Color.DARKORANGE);
	        }else if(c2.getBar().getFuryCapacity() >= 100) {
                c2.getBar().getProgressBar().getFuryRectangle().setFill(Color.DARKORANGE);
            }
	        return lightDamage;
	    }
		return 0;
	}

}
