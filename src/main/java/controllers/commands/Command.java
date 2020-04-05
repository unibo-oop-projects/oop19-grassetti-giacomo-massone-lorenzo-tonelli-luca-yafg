package controllers.commands;

public interface Command {
    /**
     * @author Lorenzo
     * The type of attacks we can manage.
     */
    public enum ATTACK {
        LIGHT_ATTACK, STRONG_ATTACK, SPECIAL_MOVE;
    }
    
    /**
     * 
     * @author Lorenzo
     * The type of Movement we can manage.
     */
    public enum MOVEMENT {
        UP, DOWN, LEFT, RIGHT, JUMP;
    }
    
}
