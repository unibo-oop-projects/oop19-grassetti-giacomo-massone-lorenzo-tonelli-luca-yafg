package controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;
import javafx.util.Pair;
import view.View;

public class CharacterChooserController<T> {

    private ObjectProperty<Integer> characterIsChosen = new SimpleObjectProperty<>();
    private static final String PATH1 = "src/main/resources/characters/player";
    private static final String PATH2 = "/idle/Idle_000.png";
    private static final int NUMBER_OF_CHARACTERS = 4;
    private static final int NUMBER_OF_FIGHTERS = 2;
    private List<Integer> fighters = new ArrayList<>();

    public CharacterChooserController(View<T> view) {
        List<Pair<String, Image>> list = new ArrayList<>();
        String path;
        
        for(int i = 0; i < NUMBER_OF_CHARACTERS; i++) {
            path = PATH1 + i + PATH2;
            Image img;
            try {
                img = new Image(new FileInputStream(path));
                list.add(new Pair<String, Image>("player " + i, img));
            } catch (FileNotFoundException e1) {
                System.out.println("Unexpected error: file " + path + " not found");
                e1.printStackTrace();
            }
        }

        this.characterIsChosen.addListener(e -> {
            this.fighters.add(this.characterIsChosen.get());
            if(this.fighters.size() == NUMBER_OF_FIGHTERS) {
                //TODO: call the Game Field Controller
            }
        });
        view.setView(view.getGameViewFactory().getCharacterChooser(list, this.characterIsChosen));
    }
}
