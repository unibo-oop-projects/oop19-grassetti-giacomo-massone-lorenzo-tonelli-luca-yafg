package controllers.commands;

public class Movement implements Command{
    
    /**
     * @param takes the direction of the movement ( up, down, left, right or a jump ).
     */
    public void execute(MOVEMENT dir) {
        switch (dir) {
        case UP:
            System.out.println("Up");
            break;
        case DOWN:
            System.out.println("Down");
            break;
        case RIGHT:
            System.out.println("Right");
            break;
        case LEFT:
            System.out.println("Left");
            break;
        case JUMP:
            System.out.println("Jump");
            break;
        }
    }
    
}
