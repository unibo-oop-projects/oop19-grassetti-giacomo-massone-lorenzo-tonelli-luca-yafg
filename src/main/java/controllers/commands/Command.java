package controllers.commands;

public interface Command {

    public enum TYPE {

        JUMP;

        public enum ATTACK {
            LIGHT_ATTACK, STRONG_ATTACK, SPECIAL_MOVE;
        }

        public enum MOVEMENT {
            UP, DOWN, LEFT, RIGHT
        }

    }

    // method to execute the proper action of the class
    public abstract void execute();

}
