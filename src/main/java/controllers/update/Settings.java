package controllers.update;

import controllers.animations.AnimatedImage;
import model.Character;

public class Settings {
    public void updateCharacters (final Character c, AnimatedImage sprite, double elapsedSeconds){
        int horiz = 0 ;
        int vert = 0 ;
        
        // Test variable
        int walking_index = 0;
                
        if (c.isLeft()) {
          horiz = horiz - 3 ;
            sprite.setNextFrame(walking_index++);
        }
        if (c.isRight()) {
            horiz = horiz + 3 ;
            sprite.setNextFrame(walking_index++);
        }

        c.setX(c.clamp(c.getX() + horiz * c.getSpeed() * elapsedSeconds, c.getMinX(), c.getMaxX()));

       
        if (c.isUp() && !c.getJumpStatement()) {
            c.setJumpStatement(true);
        }
        if(c.getJumpStatement()) {
            vert-=c.getJumpSpeed();// Move the player on the y-axis based on the strength of the jump.
            c.setJumpSpeed(c.getJumpSpeed()-0.45);
        }
        if(c.getY() >= 450) {
            c.setJumpSpeed(12);
            c.setJumpStatement(false);
            c.setY(450);
        }
        if (c.isDown()) vert = vert + 1 ;

        c.setY(c.clamp(c.getY() + vert * c.getSpeed() * elapsedSeconds, c.getMinY(), c.getMaxY()));
    }
}
