package controllers.commands;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Game extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        Pane gamePane = new Pane();
        gamePane.setPrefSize(800, 800);

        Scene scene = new Scene(gamePane);

        Player player1 = new Player(0, 750, 0, 750);
        player1.setX(200);
        player1.setY(400);
        gamePane.getChildren().add(new PlayerView(player1, Color.STEELBLUE).getView());
        new PlayerController(player1, KeyCode.A, KeyCode.D, KeyCode.W, KeyCode.S).register(scene);

        Player player2 = new Player(0, 750, 0, 750);
        player2.setX(600);
        player2.setY(400);
        gamePane.getChildren().add(new PlayerView(player2, Color.CORAL).getView());
        new PlayerController(player2, KeyCode.LEFT, KeyCode.RIGHT, KeyCode.UP, KeyCode.DOWN).register(scene);

        AnimationTimer gameLoop = new AnimationTimer() {

            private long lastUpdate = 0 ;

            @Override
            public void handle(long now) {

                // first iteration:
                if (lastUpdate == 0) {
                    lastUpdate = now ;
                    return ;
                }

                long elapsedNanoSeconds = now - lastUpdate ;
                double elapsedSeconds = elapsedNanoSeconds / 1_000_000_000.0 ;
                player1.move(elapsedSeconds);
                player2.move(elapsedSeconds);

                lastUpdate = now ;
            }
        };

        gameLoop.start();

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}