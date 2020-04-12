package controllers.commands;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class Player {
    private final DoubleProperty x = new SimpleDoubleProperty();
    private final DoubleProperty y = new SimpleDoubleProperty();
    private boolean up ;
    private boolean down ;
    private boolean left ;
    private boolean right ;

    private final double minX ;
    private final double maxX ;
    private final double minY ;
    private final double maxY ;

    public Player(double minX, double maxX, double minY, double maxY) {
        this.minX = minX ;
        this.maxX = maxX ;
        this.minY = minY ;
        this.maxY = maxY ;
    }


    private static final double SPEED = 100 ; // pixels/second

    public void move(double elapsedSeconds) {
        int horiz = 0 ;
        if (isLeft()) horiz = horiz - 1 ;
        if (isRight()) horiz = horiz + 1 ;

        setX(clamp(getX()+horiz * SPEED * elapsedSeconds, minX, maxX));

        int vert = 0 ;
        if (isUp()) vert = vert - 1 ;
        if (isDown()) vert = vert + 1 ;

        setY(clamp(getY()+vert * SPEED * elapsedSeconds, minY, maxY));
    }

    // return value "clamped" between minValue and maxValue:
    private double clamp(double value, double minValue, double maxValue) {
        if (value < minValue) return minValue ;
        if (value > maxValue) return maxValue ;
        return value ;
    }

    public DoubleProperty xProperty() {
        return x ;
    }

    public final double getX() {
        return xProperty().get();
    }

    public final void setX(double x) {
        xProperty().set(x);
    }

    public DoubleProperty yProperty() {
        return y ;
    }

    public final double getY() {
        return yProperty().get();
    }

    public final void setY(double y) {
        yProperty().set(y);
    }   

    public final boolean isUp() { return up ;}  
    public final void setUp(boolean up) { this.up = up ;}
    public final boolean isDown() { return down ; }
    public final void setDown(boolean down) { this.down = down ; }
    public final boolean isLeft() { return left; }
    public final void setLeft(boolean left) { this.left = left ;}   
    public final boolean isRight() { return right ; }
    public final void setRight(boolean right) { this.right = right ;}       

}