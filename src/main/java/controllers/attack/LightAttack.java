package controllers.attack;

public class LightAttack extends AttackCommand {

	private int lightDamage = 5;
	
	/**
     * Triggers the attack:
     * @return 0 if the player doesn't manage to attack, else if returns the damage.
     */
	@Override
	public int hit() {
		return lightDamage;
	}

}
