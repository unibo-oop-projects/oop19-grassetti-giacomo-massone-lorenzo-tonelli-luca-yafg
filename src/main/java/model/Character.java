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

import java.io.FileNotFoundException;
import javafx.scene.image.Image;
import view.gamefield.Sprite;

public class Character extends Sprite{

    private Indicator bar;

    /**
     * DIRECTION FLAGS Booleans indicative of the direction our character is
     * pointing to.
     */
    private boolean up;
    private boolean down;
    private boolean left;
    private boolean right;
    private boolean lightAttacking;
    private boolean strongAttacking;
    private boolean jump = false;
    private boolean dead = false;
    
    private boolean specialAttack = false;
    private boolean furyFull = true;
    private boolean player1;
    private double imageWidth;
    private double imageHeight; 




    

    /**
     * MOVEMENT CONSTANTS [ already moved ]
     */
    private double speed_jump = 6;
    private final double def_speed_jump = 6;
    private double SPEED = 350; // pixels/second
    private final double def_speed = 350;
    private final int id;
    
    /**
     * Constructor Set position (x,y), height and width.
     * 
     * @param path,
     * @param minX,
     *                  @param minY, @param maxX, @param maxY
     * @throws FileNotFoundException
     *                                   if path is not valid.
     */

    public Character(Image image, boolean player1,int id) throws FileNotFoundException {
        super(0,0,image);

        this.id=id;
        this.player1=player1;
        
        // setting the fit height and width of the image view default
        this.setImageHeight(this.getImage().getHeight());
        this.setImageWidth(this.getImage().getWidth());
        

        // Setting the preserve ratio of the image view default
        this.getImageView().setPreserveRatio(true);


        // setting the fit height and width of the image view default
        this.getImageView().setFitHeight(400);
        this.getImageView().setFitWidth(200);
        
        // Setting the preserve ratio of the image view default
        this.getImageView().setPreserveRatio(true);

        this.bar = new Indicator(100,player1);
        
        if(!player1)
            this.orientation=false;
    }

    // CHARACTER VISUALIZATION

    public Indicator getBar() {
        return this.bar;
    }

    /*public Indicator getFury() {
        return this.fury;
    /*

    /**
     * A method to update the current frame of this character
     * 
     * @param nextFrame
     *                      is the image that will substitute the current frame
     */
    // CHARACTER POSITION MANAGEMENT [ already moved in CharacterMovement ]

    /** set position x of the Character */

    /**
     * FACE ORIENTATION
     * 
     */
    private boolean orientation = true;

    // CHARACTER POSITION MANAGEMENT [ already moved in CharacterMovement ]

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
   

    /** @return jump speed of the Character */
    public double getJumpSpeed() {
        return this.speed_jump;
    }

    /** set the jump speed of the character */
    public void setJumpSpeed(final double value) {
        this.speed_jump = value;
    }

    /** @return the speed of the Character */
    public synchronized double getSpeed() {
        return this.SPEED;
    }
    
    public synchronized double getDefaultSpeed() {
        return this.def_speed;
    }

    /**
     * A method to set character speed of movement
     * 
     * @param d
     *              is the speed that has to be set instead of the current one
     */
    public synchronized void setSpeed(double d) {
        this.SPEED = d;
    }

    // FLAGS MANAGEMENT

    /**
     * A set of methods to get and set the current direction of the character.
     * 
     */
    public final boolean isUp() {
        return up;
    }

    public final void setUp(boolean up) {
        this.up = up;
    }

    public final boolean isDown() {
        return down;
    }

    public final void setDown(boolean down) {
        this.down = down;
    }

    public final boolean isLeft() {
        return left;
    }

    public final void setLeft(boolean left) {
        this.left = left;
    }

    public final boolean isRight() {
        return right;
    }

    public final void setRight(boolean right) {
        this.right = right;
    }

    public final boolean isLightAttacking() {
        return lightAttacking;
    }

    public final void setLightAttacking(boolean attack) {
        this.lightAttacking = attack;
    }
    
    public final boolean isStrongAttacking() {
        return strongAttacking;
    }

    public final void setStrongAttacking(boolean attack) {
        this.strongAttacking = attack;
    }
    
    public final void setJumping(boolean up) {
        this.up = up;
    }

    public final boolean getJumpStatement() {
        return this.jump;
    }

    public final void setJumpStatement(final boolean value) {
        this.jump = value;
    }
    
    public void setDead() {
        this.dead = true;
    }

    public boolean isSpecialAttack() {
        return specialAttack;
    }

    public void setSpecialAttack(boolean specialAttack) {
        this.specialAttack = specialAttack;
    }

    public boolean isFuryFull() {
        return furyFull;
    }

    public void setFuryFull(boolean furyFull) {
        this.furyFull = furyFull;
    }

    public final boolean isOrientation() {
        return orientation;
    }

    public final void setOrientation(final boolean orientation) {
        this.orientation = orientation;
    }

    public int getId() {
        return this.id;
    }

    public boolean isPlayer1() {
        return player1;
    }

    public double getDef_speed_jump() {
        return def_speed_jump;
    }
    public void setImageWidth(double imageWidth) {
        this.imageWidth = imageWidth;
    }

    public void setImageHeight(double imageHeight) {
        this.imageHeight = imageHeight;
    }

    public double getImageWidth() {
        return imageWidth;
    }

    public double getImageHeight() {
        return imageHeight;
    }
    
    

}
