package model;

import java.io.File;

import javafx.scene.media.Media;
import model.MediaSound.Sounds;

public abstract class MediaSound {


public static enum Sounds{
       L_ATTACK(""),
       S_ATTACK(""),
       JUMP(""),
       MUSIC_FIGHT("src/main/resources/sounds/musicFight.mp3"),
       MUSIC_MENU(""),
       DEATH(""),
       SPECIAL_MOVE("");
       
       private String sound;
       
       private Sounds(String soundPath) {
           this.sound = soundPath;
       }
       
       public String getMediaPath() {
           return this.sound;
       }
      
   }
   
   private Media sound;
   
   public MediaSound(Sounds type) { 
       this.sound = new Media(new File(type.getMediaPath()).toURI().toString());
       
   }
   
   public Media getSound() {
       return this.sound;
   }
   
   

}
