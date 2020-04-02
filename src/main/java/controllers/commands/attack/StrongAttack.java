package controllers.commands.attack;

public class StrongAttack extends AttackCommand {

	private int damage = 10;
	
	@Override
	public int hit() {
		/* check if the current state of the player is able to perform an attack:
		 * if unable to do attack "break" execution of the attack or return 0;
		 * else if ----> animate the sprite to perform the light attack move
		 * 				if (player sprite manages to hit opponent)
		 * 					return damage
		 * 				else if
		 * 					terminate animation without returning any damage to the opponent 
		*/ 
		return damage;
	}

}
