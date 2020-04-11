package controllers.commands;

import model.Character;

public class Movement implements Command{
    
    /**
     * @param c - takes in input the character that moves;
     * @param dir - takes the direction of the movement ( up, down, left, right or a jump ).
     * 
     */
    public void move(Character c , MOVEMENT dir) {
        switch (dir) {
        case UP:
            c.setY((int)c.getY()-15);
            break;
        case DOWN:
            c.setY((int)c.getY()+15);
            break;
        case RIGHT:
            c.setX((int)c.getX()+15);
            break;
        case LEFT:
            c.setX((int)c.getX()-15);
            break;
        }
    }
    
}
