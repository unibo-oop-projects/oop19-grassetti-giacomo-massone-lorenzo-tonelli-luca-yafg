package controller;

import java.util.HashMap;
import java.util.Map;

import com.sun.javafx.collections.ObservableMapWrapper;

import javafx.application.Platform;
import javafx.collections.ObservableMap;
import javafx.scene.Group;
import view.factory.GameViewFactory;

public class MainMenuController {

    public MainMenuController(GameViewFactory factory) {
        Map<String, Runnable> map = new HashMap<>();
        map.put("New Game", () -> new CharacterChooserController(factory));
        map.put("Exit", () -> {
            Platform.exit();
            System.exit(0);
        });
        ObservableMap<String, Runnable> entries = new ObservableMapWrapper<>(map);
        System.out.println(entries.values());
        factory.getMainMenu(entries);
    }
}
