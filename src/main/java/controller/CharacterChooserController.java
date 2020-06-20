package controller;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.animation.AnimationTimer;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;
import javafx.util.Pair;
import view.View;

public class CharacterChooserController<T> {

    private ObjectProperty<Integer> property;
    private static final String PATH1 = "src/main/resources/characters/player";
    private static final String PATH2 = "/idle/Idle_000.png";
    private static final int NUMBER_OF_CHARACTERS = 4;
    private List<Integer> fighters = new ArrayList<>();

    public CharacterChooserController(View<T> view, int numberOfFighters) {
        
        if(numberOfFighters > CharacterChooserController.NUMBER_OF_CHARACTERS || numberOfFighters <= 0) {
            throw new Exception();
        }

        List<Pair<String, Image>> list = new ArrayList<>();

        for(int i = 0; i < CharacterChooserController.NUMBER_OF_CHARACTERS; i++) {
            Image img = new Image(new FileInputStream(this.PATH1 + i + this.PATH2));
            list.add(new Pair<String, Image>("player " + i, img));
        }

        this.property.addListener(e -> {
            this.fighters.add(this.property.get());
            if(this.fighters.size() == numberOfFighters) {
                this.switchView();
            }
        });
        view.setView(view.getGameViewFactory().getCharacterChooser());
    }
    
    public void attachTimer(AnimationTimer timer) {
        timer.start();
    }

    private void switchView() {
        
    }
}
