package controller;

import java.util.HashMap;
import java.util.Map;

import com.sun.javafx.collections.ObservableMapWrapper;

import javafx.application.Platform;
import javafx.collections.ObservableMap;
import view.View;

public class MainMenuController<T> {

    public MainMenuController(View<T> view) {
        Map<String, Runnable> map = new HashMap<>();
        map.put("New Game", () -> new CharacterChooserController<T>(view));
        map.put("Exit", () -> {
            Platform.exit();
            System.exit(0);});
        ObservableMap<String, Runnable> entries = new ObservableMapWrapper<>(map);
        view.setView(view.getGameViewFactory().getMainMenu(entries));
    }
}
