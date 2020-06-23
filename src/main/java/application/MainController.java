package application;


import java.io.FileNotFoundException;
import java.util.List;
import java.util.Optional;

import javafx.animation.AnimationTimer;
import javafx.stage.Stage;

public class MainController {
    private static boolean gameFinished=false;
    
    private Optional<Game> actualGame=Optional.empty();
    public MainController(final List <Integer> li, String background, Stage stage) {
        this.createNewGame(li, background, stage);
    }
    
    private void createNewGame(final List <Integer> li, String background, Stage stage) {
        this.actualGame=Optional.ofNullable(GameBuilder.newBuilder(stage)
                                               .background(background)
                                               .floor(background)
                                               .characters(li)
                                               .build());
    }
    
    public AnimationTimer getGameStage() {
        if(actualGame.isPresent()) {
            return new AnimationTimer() {
                
                private long lastUpdate = 0;
                private Game actual=actualGame.get();
    
                public void handle(long currentNanoTime) {
                    
                    // The first iteration our Animation Timer does
                    if (lastUpdate == 0) {
                        lastUpdate = currentNanoTime;
                        return;
                    }
    
                    double t = (currentNanoTime - actual.getStartNanoTime()) / 1000000000.0;
                    double elapsedNanoSeconds = (double) currentNanoTime - lastUpdate;
                    double elapsedSeconds = elapsedNanoSeconds / 1_000_000_000.0;
    
                    
                    // background image clears canvas
                    actual.getGc().drawImage(actual.getBackground(), 0, 0,GameBuilder.W,GameBuilder.H);
                    actual.getGc().drawImage(actual.getFloor().getImage(), 0, actual.getFloor().getY(),actual.getFloor().getWidth(),actual.getFloor().getHeight());
    
                    // we use the settings class to update the sprites coordinates and their
                    // representation on screen
                    actual.getSt1().updateCharacterPosition(actual.getPlayer1(), actual.getPlayer2(), elapsedSeconds);
                    actual.getSt2().updateCharacterPosition(actual.getPlayer2(), actual.getPlayer1(), elapsedSeconds);
                    try {
                        actual.getSt1().drawPlayer(t,actual.getPlayer1());
                        actual.getSt2().drawPlayer(t,actual.getPlayer2());
                    } catch (FileNotFoundException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                    if(!(actual.getSt1().isRunGame()&&actual.getSt2().isRunGame())) {
                        MainController.setGameFinished(true);
                        //actual.getStage().hide();
                        this.stop();
                    }
                    
                    
                    lastUpdate = currentNanoTime;
                }
            };
        }
        return null;
    }
    


    public static boolean isGameFinished() {
        return gameFinished;
    }

    public static void setGameFinished(boolean gameFinished) {
        MainController.gameFinished = gameFinished;
    }



    
}
