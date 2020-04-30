package controllers.update;

import model.Character;

public class Settings {
    
    /**
     * Updates the current position of the character based to the current speed and to the elapsed time.
     * @param c is the character that has to be moved
     * @param elapsedSeconds since the last call of the method
     */
    public void updateCharacterPosition (final Character c, double elapsedSeconds){
        int horiz = 0 ;
        int vert = 0 ;
                
        if (c.isLeft()) horiz = horiz - 3 ;
        
        if (c.isRight()) horiz = horiz + 3 ;
        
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
