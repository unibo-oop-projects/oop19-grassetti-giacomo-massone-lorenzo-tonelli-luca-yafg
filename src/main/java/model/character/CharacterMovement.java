package model.character;

import javafx.scene.image.ImageView;

public class CharacterMovement {
    
    private ImageView sprite;
    private double speed_jump = 13;
    private static double SPEED = 350; // pixels/second
    
    /**
     * Constructor of the class
     * @param c is the Character which movement is managed in this class 
     */
    public CharacterMovement(ImageView s) {
        this.sprite = s;
    }
    
    /** set position x of the Character */
    public void setX(double value) {
        this.sprite.setX(value);

    }

    /** set position y of the Character */

    public void setY(double value) {
        this.sprite.setY(value);
    }

    /** set position x of the Character */
    public double getX() {
        return this.sprite.getX();
    }

    /** @return position y of the Character */
    public double getY() {
        return this.sprite.getY();
    }

    /** @return width of the Character */
    public double getWidth() {
        return this.sprite.getFitWidth();
    }

    /** @return height of the Character */
    public double getHeight() {
        return this.sprite.getFitHeight();
    }
    
    /**
     * 
     * @param value
     *                     of the character in a "clamped" moment
     * @param minValue
     *                     is the minimum our value could be
     * @param maxValue
     *                     is the maximum our value could be
     *                     
     * @return value if it is a legal position, otherwise minValue or maxValue based
     *         on context.
     */
    public double clamp(double value, double minValue, double maxValue) {
        if (value < minValue)
            return minValue;
        if (value > maxValue)
            return maxValue;
        return value;
    }

    
    /** @return jump speed of the Character */
    public double getJumpSpeed() {
        return this.speed_jump;
    }

    /** set the jump speed of the character */
    public void setJumpSpeed(final double value) {
        this.speed_jump = value;
    }

    /** @return the speed of the Character */
    public double getSpeed() {
        return SPEED;
    }

    /**
     * A method to set character speed of movement
     * @param d is the speed that has to be set instead of the current one
     */
    public void setSpeed(double d) {
        SPEED = d;
    }
    
    
    
}
