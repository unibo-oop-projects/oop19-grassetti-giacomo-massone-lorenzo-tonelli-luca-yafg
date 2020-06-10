
package controllers.animations;

import java.io.File;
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
     * Gets the right attack state frame.
     * @param index is the index of the correct frame
     * @return the right attack frame
     */
    public Image getLightAttackFrame(int index) {
        if (index == 9) {
            this.player.setAttacking(false);
        } else {
            this.player.setAttacking(true);
        }
        return lightAtk.get(index);
    }
  
    /**
     * Gets the right attack state frame.
     * @param index is the index of the correct frame
     * @return
     */
    public Image getStrongAttackFrame(int index) {
        if (index == 9) {
            this.player.setAttacking(false);
        } else {
            this.player.setAttacking(true);
        }
        return strongAtk.get(index);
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
        // Idle
        int size = new File(String.format("src/main/resources/characters/player%d/idle/", playerID)).list().length;
        for (int i = 0; i < size; i++) {
            String idlePath = String.format("src/main/resources/characters/player%d/idle/Idle_00%d.png", playerID, i);
            Image idleFrame = new Image(new FileInputStream(idlePath));
            this.idle.add(idleFrame);
        }
        // Walk
        size = new File(String.format("src/main/resources/characters/player%d/walk/", playerID)).list().length;
        for (int i = 0; i < size; i++) {
            String walkPath = String.format("src/main/resources/characters/player%d/walk/Walk_00%d.png", playerID, i);
            Image walkFrame = new Image(new FileInputStream(walkPath));
            this.walk.add(walkFrame);
        }
        // Light Attack
        size = new File(String.format("src/main/resources/characters/player%d/attack/", playerID)).list().length;
        System.out.println(size);
        for (int i = 0; i < size; i++) {
            String lightAtkPath = String.format("src/main/resources/characters/player%d/attack/Attack_00%d.png", playerID, i);
            Image lightAtkFrame = new Image(new FileInputStream(lightAtkPath));
            this.lightAtk.add(lightAtkFrame);
        }
        // Strong Attack 
        size = new File(String.format("src/main/resources/characters/player%d/strong_attack/", playerID)).list().length;
        for (int i = 0; i < size; i++) {
            String strongAtkPath = String.format("src/main/resources/characters/player%d/strong_attack/Strong_Attack_00%d.png", playerID, i);
            Image strongAtkFrame = new Image(new FileInputStream(strongAtkPath));
            this.strongAtk.add(strongAtkFrame);
        }
        // Jump
        size = new File(String.format("src/main/resources/characters/player%d/jump/", playerID)).list().length;
        for (int i = 0; i < size; i++) {
            String jumpPath = String.format("src/main/resources/characters/player%d/jump/Jump_00%d.png", playerID, i);
            Image jumpFrame = new Image(new FileInputStream(jumpPath));
            this.jump.add(jumpFrame);
        }
    }
    
    
    
    
    
/*public void initImageList(int playerID) throws FileNotFoundException {
        for (int i = 0; i < 10; i++) {
                // A better management could be get by using Streams
                String idlePath = String.format("src/main/resources/characters/player%d/idle/Idle_00%d.png", playerID, i);
                String walkPath = String.format("src/main/resources/characters/player%d/walk/_00%d.png", playerID, i);
                String lightAtkPath = String.format("src/main/resources/characters/player%d/attack/Attack_00%d.png", playerID, i);
                String strongAtkPath = String.format("src/main/resources/characters/player%d/strong_attack/Strong_Attack_00%d.png", playerID, i);
                String jumpPath = String.format("src/main/resources/characters/player%d/jump/Jump_00%d.png", playerID, i);
                Image idleFrame = new Image(new FileInputStream(idlePath));
                Image walkFrame = new Image(new FileInputStream(walkPath));
                Image lightAtkFrame = new Image(new FileInputStream(lightAtkPath));
                Image strongAtkFrame = new Image(new FileInputStream(strongAtkPath));
                Image jumpFrame = new Image(new FileInputStream(jumpPath));
                this.idle.add(idleFrame);
                this.walk.add(walkFrame);
                this.lightAtk.add(lightAtkFrame);
                this.strongAtk.add(strongAtkFrame);
                this.jump.add(jumpFrame);
            }
    }*/
}

