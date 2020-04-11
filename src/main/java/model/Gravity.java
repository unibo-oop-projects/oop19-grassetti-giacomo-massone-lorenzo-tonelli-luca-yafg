/** 
 * This class represents the gravity logic.
 * @author Luca Tonelli
 * @version 1.1 
 */
package model;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import controllers.commands.Command.MOVEMENT;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Gravity {
    public final static int GRAVITY=10;
    int speed_jump=70;
    public Pair<Integer,Integer> nextPosExpected(Pair <Integer,Integer> start_pos, int speed, MOVEMENT dir ) {
        // Basic movement on the x-axis.
        int x=start_pos.getX();
        int y=start_pos.getY();
        if (dir.equals(MOVEMENT.RIGHT))
         x += speed;
        else if (dir.equals(MOVEMENT.LEFT))
         x -= speed;
        
        // Jump code
        if (dir.equals(MOVEMENT.UP) || y >= 450) // Must be on the ground to jump.

        
            y -= speed_jump; // Move the player on the y-axis based on the strength of the jump.
            speed_jump -= 5; // Gradually decrease the strength of the jump by the player's weight.
        
        if (y >= 450) {
            speed_jump=70;
            y = 450; // Ensure the player does not fall through the floor.
        }
        
        return new Pair<Integer,Integer> (x,y);
    
  }
}
