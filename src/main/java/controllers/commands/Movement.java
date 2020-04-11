package controllers.commands;

import model.Character;
import model.Gravity;
import model.Pair;

public class Movement implements Command{
    Gravity g=new Gravity();
    /**
     * @param c - takes in input the character that moves;
     * @param dir - takes the direction of the movement ( up, down, left, right or a jump ).
     * 
     */
    public void move(Character c , MOVEMENT dir) {
        
        Pair<Integer,Integer> pos= g.nextPosExpected(new Pair<Integer,Integer> ((int)c.getX(),(int)c.getY()), 5,dir );
        c.setX(pos.getX());
        c.setY(pos.getY());
    }
    
}
