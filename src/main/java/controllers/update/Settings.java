package controllers.update;

import controllers.animations.AnimatedImage;
import model.Character;



public class Settings {
    private final static int COLLISION_BOUNDS=3;
    private static final double COLLISION_BOUND = 0;
    

    public void updateCharacterPosition (final Character c1,final Character c2, AnimatedImage sprite, double elapsedSeconds, final double floor){
        int horiz = 0 ;
        int vert = 0 ;
                
        if (c1.isLeft() && this.collisionsControlerLeft(c1, c2)) horiz = horiz - 3 ;
        
        if (c1.isRight() && this.collisionsControlerRight(c1, c2)) horiz = horiz + 3 ;
        
        c1.setX(c1.clamp(c1.getX() + horiz * c1.getSpeed() * elapsedSeconds, c1.getMinX(), c1.getMaxX()));

       
        if (c1.isUp() && !c1.getJumpStatement()) {
            c1.setJumpStatement(true);
        }
        if(c1.getJumpStatement()) {
            vert-=c1.getJumpSpeed();// Move the player on the y-axis based on the strength of the jump.
            c1.setJumpSpeed(c1.getJumpSpeed()-0.45);
        }
        if(c1.getY() >= floor ) {
            c1.setJumpSpeed(12);
            c1.setJumpStatement(false);
            c1.setY(floor);
        }
        if (c1.isDown()) vert = vert + 1 ;
        c1.setY(c1.clamp(c1.getY() + vert * c1.getSpeed() * elapsedSeconds, c1.getMinY(), c1.getMaxY()));
    }
    
    private boolean collisionsControlerRight(final Character c1, final Character c2) {
        if(this.determinateFirstCharacterPosition(c1.getX(), c2.getX())) {
            if(c1.getX()+c1.getWidth()-Settings.COLLISION_BOUND>c2.getX() && c1.isRight() && this.collisionsControlerJump(c1, c2)) {
                return false;
            }
            return true;
        }
        return true;
    }
    
    private boolean collisionsControlerLeft(final Character c1, final Character c2) {
        if(this.determinateFirstCharacterPosition(c2.getX(), c1.getX())) {
            if(c1.getX()+Settings.COLLISION_BOUND<c2.getX()+c2.getWidth() && c1.isLeft() && this.collisionsControlerJump(c1, c2)) {
                return false;
            }
            return true;
        }
        return true;
    }
    
    private boolean collisionsControlerJump(final Character c1, final Character c2) {
       
            if(c1.getY()-Settings.COLLISION_BOUND+c1.getHeight()<c2.getY() && c1.getJumpStatement()) {
                return false;
                
            }
            return true;
    
    }
    
    private boolean determinateFirstCharacterPosition(final double x1, final double x2) {
        return (x1>x2)?false:true;
    }
    

    
    

}
