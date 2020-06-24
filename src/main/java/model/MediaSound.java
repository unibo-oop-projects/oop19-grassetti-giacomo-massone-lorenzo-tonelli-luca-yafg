<<<<<<< HEAD
package model;

import java.io.File;
import java.util.concurrent.TimeUnit;

import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public abstract class MediaSound {
    
    public static enum Sounds{
           L_ATTACK("src/main/resources/sounds/l_attack.mp3"),
           S_ATTACK("src/main/resources/sounds/s_attack.mp3"),
           L_HIT("src/main/resources/sounds/oof.mp3"),
           S_HIT("src/main/resources/sounds/oof_errape.mp3"),
           JUMP("src/main/resources/sounds/jump.wav"),
           MUSIC_FIGHT("src/main/resources/sounds/musicFight.mp3"),
           MUSIC_MENU(""),
           DEATH(""),
           SPECIAL_MOVE_0("src/main/resources/sounds/s_move_0.wav"),
           SPECIAL_MOVE_1("src/main/resources/sounds/s_move_1.wav"),
           SPECIAL_MOVE_2("src/main/resources/sounds/s_move_2.wav"),
           SPECIAL_MOVE_3("src/main/resources/sounds/s_move_3.wav");
           
           private String sound;
           private MediaPlayer mp;
           
           private Sounds(String soundPath) {
               this.sound = soundPath;
           }
           
           public MediaPlayer getMediaPath(Sounds type) {
               return new MediaPlayer(new Media(new File(this.sound).toURI().toString()));
           }
           
           
           public void playMedia(Sounds type) {
               Service <Void> playMedia=new Service<Void>() {
                   @Override
                   protected Task<Void> createTask() {
                       return new Task<Void>() {
                           protected Void call() throws Exception {
                               mp = new MediaPlayer(new Media(new File(sound).toURI().toString()));
                               mp.setVolume(0.1);
                               mp.play();
                               return null;
                           }
                       };
                   }
               };
               playMedia.restart();
           }
           
           
           public void playSound(Sounds type) {
               Service <Void> playSound=new Service<Void>() {
                   @Override
                   protected Task<Void> createTask() {
                       return new Task<Void>() {
                           protected Void call() throws Exception {
                               AudioClip ac = new AudioClip(new File(sound).toURI().toString());
                               ac.play();
                               return null;
                           }
                       };
                   }
               };
               playSound.restart();
           }
           
           
    }

}
||||||| merged common ancestors
=======
package model;

import java.io.File;
import java.util.concurrent.TimeUnit;

import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public abstract class MediaSound {
    
    public static enum Sounds{
           L_ATTACK("src/main/resources/sounds/l_attack.mp3"),
           S_ATTACK("src/main/resources/sounds/s_attack.mp3"),
           L_HIT("src/main/resources/sounds/oof.mp3"),
           S_HIT("src/main/resources/sounds/oof_errape.mp3"),
           JUMP("src/main/resources/sounds/jump.wav"),
           MUSIC_FIGHT("src/main/resources/sounds/musicFight.mp3"),
           MUSIC_MENU(""),
           DEATH(""),
           SPECIAL_MOVE_0("src/main/resources/sounds/s_move_0.wav"),
           SPECIAL_MOVE_1("src/main/resources/sounds/s_move_1.wav"),
           SPECIAL_MOVE_2("src/main/resources/sounds/s_move_2.wav"),
           SPECIAL_MOVE_3("src/main/resources/sounds/s_move_3.wav");
           
           private String sound;
           private MediaPlayer mp;
           
           private Sounds(String soundPath) {
               this.sound = soundPath;
           }
           
           public MediaPlayer getMediaPath(Sounds type) {
               return new MediaPlayer(new Media(new File(this.sound).toURI().toString()));
           }
           
           
           public void playMedia(Sounds type) {
               Service <Void> playMedia=new Service<Void>() {
                   @Override
                   protected Task<Void> createTask() {
                       return new Task<Void>() {
                           protected Void call() throws Exception {
                               mp = new MediaPlayer(new Media(new File(sound).toURI().toString()));
                               mp.setVolume(0.3);
                               mp.play();
                               return null;
                           }
                       };
                   }
               };
               playMedia.restart();
           }
           
           
           public void playSound(Sounds type) {
               Service <Void> playSound=new Service<Void>() {
                   @Override
                   protected Task<Void> createTask() {
                       return new Task<Void>() {
                           protected Void call() throws Exception {
                               AudioClip ac = new AudioClip(new File(sound).toURI().toString());
                               ac.play();
                               return null;
                           }
                       };
                   }
               };
               playSound.restart();
           }
           
           
    }

}
>>>>>>> 8f3f9aba9eebf76cdfd127c8c771cfc80c68fe50
