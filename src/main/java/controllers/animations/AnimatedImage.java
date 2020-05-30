package controllers.animations;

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
    private List<Image> attack = new LinkedList<Image>();
    private List<Image> jump = new LinkedList<Image>();
    private Character player;
    private double duration = 0.050;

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
     * @param time are the elapsed seconds from the first launch of the AnimationTimer
     * @return
     */
    public Image getLightAttackFrame(double time) {
        int index = (int) ((time % (attack.size() * duration)) / duration);
        if (index == 9) {
            this.player.setAttacking(false);
        }
        return attack.get(index);
    }
    
    /**
     * Gets the right attack state frame.
     * @param time are the elapsed seconds from the first launch of the AnimationTimer
     * @return
     */
    public Image getStrongAttackFrame(double time) {
        int index = (int) ((time % (attack.size() * duration)) / duration);
        if (index == 9) {
            this.player.setAttacking(false);
        }
        return attack.get(index);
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
     * @param playerID is the number represting the number of the player which images have to be loaded
     * @throws FileNotFoundException
     */
    public void initImageList(int playerID) throws FileNotFoundException {
        for (int i = 0; i < 10; i++) {
                // A better management could be get by using Streams
                String idlePath = String.format("src/main/resources/characters/player%d/idle/Idle__00%d.png", playerID, i);
                String walkPath = String.format("src/main/resources/characters/player%d/walking/Run__00%d.png", playerID, i);
                String attackPath = String.format("src/main/resources/characters/player%d/attack/Attack__00%d.png", playerID, i);
                String jumpPath = String.format("src/main/resources/characters/player%d/jump/Jump__00%d.png", playerID, i);
                Image idleFrame = new Image(new FileInputStream(idlePath));
                Image walkFrame = new Image(new FileInputStream(walkPath));
                Image attackFrame = new Image(new FileInputStream(attackPath));
                Image jumpFrame = new Image(new FileInputStream(jumpPath));
                this.idle.add(idleFrame);
                this.walk.add(walkFrame);
                this.attack.add(attackFrame);
                this.jump.add(jumpFrame);
            }
    }
}
