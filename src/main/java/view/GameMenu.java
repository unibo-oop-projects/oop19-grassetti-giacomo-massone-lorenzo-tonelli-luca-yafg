package view;

import java.util.List;

import javafx.scene.control.Button;

public interface GameMenu extends GameView {

    void setMenuEntries(List<String> entries);

    List<Button> getButtonList();
}
