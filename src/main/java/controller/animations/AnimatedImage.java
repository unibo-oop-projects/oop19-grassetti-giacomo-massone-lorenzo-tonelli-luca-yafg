package controller.animations;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.List;
import javafx.scene.image.Image;
import model.Character;

public class AnimatedImage {
    
    /**
     * All the list of frames that should be displayed for different actions.
     */
    private List<Image> idle = new LinkedList<Image>();
    private List<Image> walk = new LinkedList<Image>();
    private List<Image> lightAtk = new LinkedList<Image>();
    private List<Image> strongAtk = new LinkedList<Image>();
    private List<Image> jump = new LinkedList<Image>();
    private List<Image> dead = new LinkedList<Image>();
    private Character player;
    private double duration = 0.075;

    public AnimatedImage(Character player1, int playerID) throws FileNotFoundException{
        this.player = player1;
        initImageList(playerID);
    }
 
    
    /**
     * Gets the right walking frame.
     * @param time are the elapsed seconds from the first launch of the AnimationTimer
     * @return
     */
    public Image getWalkingFrame(double time) {
        int index = (int) ((time % (walk.size() * duration)) / duration);
        return walk.get(index);
    }
    
    /**
     * Gets the right idle state frame.
     * @param time are the elapsed seconds from the first launch of the AnimationTimer
     * @return 
     */
    public Image getIdleFrame(double time) {
        int index = (int) ((time % (idle.size() * duration)) / duration);
        return idle.get(index);
    }
    
    /**
     * Gets the right idle state frame.
     * @param time are the elapsed seconds from the first launch of the AnimationTimer
     * @return 
     */
    public Image getDeadFrame(double time) {
        int index = (int) ((time % (dead.size() * duration)) / duration);
        return dead.get(index);
    }
    
    /**
     * Gets the right attack state frame.
     * @param index.get() is the index of the correct frame
     * @return the right attack frame
     */
    public Image getLightAttackFrame(int id) {
        try {
            if (id >= getLightAtkSize()) {
                this.player.setLightAttacking(false);
            } else {
                this.player.setLightAttacking(true);
            }
            return lightAtk.get(id);
        } catch (IndexOutOfBoundsException e) {}
        return null;
    }
    
    /**
     * Gets the number of frames of the Light Attack
     * @return the number of frames
     */
    public int getLightAtkSize() {
        return this.lightAtk.size();
    }
    
  
    /**
     * Gets the right attack state frame.
     * @param index is the index of the correct frame
     * @return
     */
    public Image getStrongAttackFrame(int index) {
        try {
            if (index >= getStrongAtkSize()) {
                this.player.setStrongAttacking(false);
            } else {
                this.player.setStrongAttacking(true);
            }
            return strongAtk.get(index);
        } catch (IndexOutOfBoundsException e) {}
        return null;
    }
    
    /**
     * Gets the number of frames of the Strong Attack
     * @return the number of frames
     */
    public int getStrongAtkSize() {
        return this.strongAtk.size();
    }
    
    /**
     * Gets the right jump state frame.
     * @param time are the elapsed seconds from the first launch of the AnimationTimer
     * @return
     */
    public Image getJumpFrame(double time) {
        int index = (int) ((time % (jump.size() * duration)) / duration);
        return jump.get(index);
    }
    
    /**
     * A method to return to player associated with this AnimatedImage
     * @return
     */
    public Character getPlayer() {
        return this.player;
    }
    
    /**
     * A method to initialize the list of images necessary to animate the many actions of the player.
     * @param playerID is the number representing the player that we want to use
     * @throws FileNotFoundException
     */
    public void initImageList(int playerID) throws FileNotFoundException {
        try {
            for (int i = 0; i < 10; i++) {
                    // Provare a usare gli stream
                    String idlePath = String.format("src/main/resources/characters/player%d/idle/Idle_00%d.png", playerID, i);
                    String walkPath = String.format("src/main/resources/characters/player%d/walk/Walk_00%d.png", playerID, i);
                    String lightAtkPath = String.format("src/main/resources/characters/player%d/attack/Attack_00%d.png", playerID, i);
                    String strongAtkPath = String.format("src/main/resources/characters/player%d/strong_attack/Strong_Attack_00%d.png", playerID, i);
                    String jumpPath = String.format("src/main/resources/characters/player%d/jump/Jump_00%d.png", playerID, i);
                    String deathPath = String.format("src/main/resources/characters/player%d/dead/Dead_00%d.png", playerID, i);
                    Image idleFrame = new Image(new FileInputStream(idlePath));
                    Image walkFrame = new Image(new FileInputStream(walkPath));
                    Image lightAtkFrame = new Image(new FileInputStream(lightAtkPath));
                    Image strongAtkFrame = new Image(new FileInputStream(strongAtkPath));
                    Image jumpFrame = new Image(new FileInputStream(jumpPath));
                    Image deadFrame = new Image(new FileInputStream(deathPath));
                    this.idle.add(idleFrame);
                    this.walk.add(walkFrame);
                    this.lightAtk.add(lightAtkFrame);
                    this.strongAtk.add(strongAtkFrame);
                    this.jump.add(jumpFrame);
                    this.dead.add(deadFrame);
                }
        } catch (FileNotFoundException e) {}
    }
    
}

