package controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import application.MainController;
import javafx.animation.AnimationTimer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.util.Pair;
import view.factory.GameViewFactory;
import view.factory.GameViewFactoryFX;

public class CharacterChooserController {
    private ObjectProperty<Integer> characterIsChosen = new SimpleObjectProperty<>();
    private final String PATH1 = "src/main/resources/characters/player";
    private final String PATH2 = "/idle/Idle_000.png";
    private final int NUMBER_OF_CHARACTERS = 4;
    private final int NUMBER_OF_FIGHTERS = 2;
    private List<Integer> fighters = new ArrayList<>();

    public CharacterChooserController(GameViewFactory factory, Stage stage) {
        List<Pair<String, Image>> list = new ArrayList<>();
        String path;
        
        for(int i = 0; i < NUMBER_OF_CHARACTERS; i++) {
            path = PATH1 + i + PATH2;
            Image img;
            try {
                img = new Image(new FileInputStream(path));
                list.add(new Pair<String, Image>("character " + i, img));
            } catch (FileNotFoundException e1) {
                System.out.println("Unexpected error: file " + path + " not found");
                e1.printStackTrace();
            }
        }

        characterIsChosen.addListener(e -> {
            fighters.add(characterIsChosen.get());
            System.out.println(characterIsChosen.get());
            if(fighters.size() == NUMBER_OF_FIGHTERS) {
                List<String> l = new ArrayList<>(Arrays.asList("desert", "forest", "graveyard"));
                Random rand = new Random();
                String randomBackground= l.get(rand.nextInt(l.size()));
                
                // Get the game controller
                MainController mnCont = new MainController(fighters, randomBackground, stage);
                AnimationTimer at = mnCont.getGameStage();
                if(at!=null) {
                    at.start();
                    stage.show();
                }
            }
        });

        factory.getCharacterChooser(list, this.characterIsChosen);
    }
}
