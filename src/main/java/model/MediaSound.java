package model;

import java.io.File;
import java.util.concurrent.TimeUnit;

import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public abstract class MediaSound {
    
    public static enum Sounds{
           L_ATTACK(""),
           S_ATTACK(""),
           JUMP("src/main/resources/sounds/jump.wav"),
           MUSIC_FIGHT("src/main/resources/sounds/musicFight.mp3"),
           MUSIC_MENU(""),
           DEATH(""),
           SPECIAL_MOVE("");
           
           private String sound;
           
           private Sounds(String soundPath) {
               this.sound = soundPath;
           }
           
           public MediaPlayer getMediaPath(Sounds type) {
               
               return new MediaPlayer(new Media(new File(this.sound).toURI().toString()));
           }
           
           
           public void playMedia(Sounds type) {
               //return new Media(new File(this.sound).toURI().toString());
               Service <Void> playSound=new Service<Void>() {
                   @Override
                   protected Task<Void> createTask() {
                       return new Task<Void>() {
                           protected Void call() throws Exception {
                               //TimeUnit.SECONDS.sleep(1);
                               MediaPlayer mp = new MediaPlayer(new Media(new File(sound).toURI().toString()));
                               mp.play();
                               return null;
                           }
                       };
                   }
               };
               playSound.restart();
           }
    }

}
