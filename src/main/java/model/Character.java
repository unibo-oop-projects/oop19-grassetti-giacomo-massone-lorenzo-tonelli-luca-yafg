/**
 * This class represents a personage consisting of an image,
 * a position (x,y), height and width.
 * Getter and Setter included
 * @author Giacomo Grassetti
 * @author Lorenzo Massone
 * @version 1.1 
 * 
 */

package model;

import java.io.FileInputStream; 
import java.io.FileNotFoundException;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

// This class has to be refactored!!!
public class Character {
   /**
    * Value set to identify if the character is jumping or not  
    */
    private boolean jump=false;

    private String path;
    private Image sprite_image;
    private ImageView sprite;
    
    private static final double SPEED = 350 ; // pixels/second
    
    /**
     * Booleans indicative of the direction our character is pointing to.
     */
    private boolean up;
    private boolean down;
    private boolean left;
    private boolean right;
    private boolean attacking;
    private boolean jumping;
    
    
    /**
     * Double type values about the size of the scene where the character can move.
     */
    private final double minX ;
    private final double maxX ;
    private final double minY ;
    private final double maxY ;
    //gravity    
    private double speed_jump=13;

    /**
     * Constructor 
     * Set position (x,y), height and width.
     * @param path, @param minX, @param minY, @param maxX, @param maxY
     * @throws FileNotFoundException if path is not valid.
     */

    public Character(String path, double minX, double maxX, double minY, double maxY) throws FileNotFoundException {
        
        this.path = path.toString();
        this.sprite_image = new Image(new FileInputStream(this.path));
<<<<<<< Updated upstream
        this.sprite = new ImageView(this.sprite_image); 
=======
        this.sprite = new ImageView(this.sprite_image);

        this.fury = new Indicator(0);
>>>>>>> Stashed changes
        
        this.minX = minX;
        this.maxX = maxX;
        this.minY = minY;
        this.maxY = maxY;
        
        //Setting the position of the image default
        sprite.setX(0);
        sprite.setY(475);
<<<<<<< Updated upstream
        
        //setting the fit height and width of the image view default 
        sprite.setFitHeight(400); 
        sprite.setFitWidth(200); 
        
        //Setting the preserve ratio of the image view  default
        sprite.setPreserveRatio(true);  
=======

        // setting the fit height and width of the image view default
        sprite.setFitHeight(400);
        sprite.setFitWidth(200);

        // Setting the preserve ratio of the image view default
        sprite.setPreserveRatio(true);
        
        this.health = new Indicator(100);
    }

    
    //CHARACTER VISUALIZATION
    
    public Indicator getHealt() {
        return this.health;
    }
    
    public Indicator getFury() {
        return this.fury;
>>>>>>> Stashed changes
    }
    
    /** @return the ImageView related to the path */
    public ImageView getImageView() {
        return this.sprite;
    }
    
    /** @return the Image related to the path */
    public Image getImage() {
        return this.sprite_image;
    }
    
    /**
     * A method to update the current frame of this character
     * @param nextFrame is the image that will substitute the current frame
     */
    public void setImage(Image nextFrame) {
        this.sprite_image = nextFrame;
    }
    
    /** set position x of the Character */
    public void setX(double value){
        this.sprite.setX(value);
        
    }
    
    /** set position y of the Character */

    public void setY(double value){
        this.sprite.setY(value);
    }
    
    /**
     * 
     * @param value of the character in a "clamped" moment
     * @param minValue is the minimum our value could be
     * @param maxValue is the maximum our value could be
     * @return value if it is a legal position, otherwise minValue or maxValue based on context.
     */
    public double clamp(double value, double minValue, double maxValue) {
        if (value < minValue) return minValue ;
        if (value > maxValue) return maxValue ;
        return value ;
    }
    
    
    /** set position x of the Character */
    public double getX() {
        return this.sprite.getX();
    }
    
    /** @return position y of the Character  */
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

    
    /** @return jump speed of the Character */
    public double getJumpSpeed() {
        return this.speed_jump;
    }
    
    /** set the jump speed of the character */
    public void setJumpSpeed(final double value) {
        this.speed_jump=value;
    }
    
    /** @return the speed of the Character */
    public double getSpeed() {
        return this.SPEED;
    }
    
    /**
     * A set of methods to get and set the current direction of the character.
     * 
     */
    public final boolean isUp() { return up; }
    
    public final void setUp(boolean up) { this.up = up; }
    
    public final boolean isDown() { return down; }
    
    public final void setDown(boolean down) { this.down = down; }
    
    public final boolean isLeft() { return left; }
    
    public final void setLeft(boolean left) { this.left = left; }   
    
    public final boolean isRight() { return right; }
    
    public final void setRight(boolean right) { this.right = right; }
    
    public final boolean isAttacking() { return attacking; }
    
    public final void setAttacking(boolean attack) { this.attacking = attack; }
    
    public final boolean isJumping() { return attacking; }
    
    public final void setJumping(boolean jump) { this.jump = jump; }


    public double getMinX() {
        return this.minX;
    }

    public double getMaxX() {
        return this.maxX;
    }

    public double getMinY() {
        return this.minY;
    }

    public double getMaxY() {
        return this.maxY;
    } 
    
    public final boolean getJumpStatement() {
        return this.jump;
    }
    
    public final void setJumpStatement(final boolean value) {
        this.jump=value;
    }
    
}
