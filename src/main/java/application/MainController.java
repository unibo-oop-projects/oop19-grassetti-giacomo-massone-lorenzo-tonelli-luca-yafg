package application;

import java.util.Optional;

import javafx.animation.AnimationTimer;
import javafx.stage.Stage;

public class MainController {
    private Optional<Game> actualGame;
    public MainController(final int id1, final int id2, String pathBackground, String pathFloor, Stage stage) {
        this.createNewGame(id1, id2, pathBackground, pathFloor, stage);
    }
    
    private void createNewGame(final int id1, final int id2, String pathBackground, String pathFloor, Stage stage) {
        this.actualGame=Optional.of(GameBuilder.newBuilder(stage)
                                               .background(pathBackground)
                                               .floor(pathFloor)
                                               .characters(id1,id2)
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
                    actual.getSt1().drawPlayer(t,actual.getPlayer1());
                    actual.getSt2().drawPlayer(t,actual.getPlayer2());
    
                    lastUpdate = currentNanoTime;
                }
            };
        }
        return null;
    }
}
