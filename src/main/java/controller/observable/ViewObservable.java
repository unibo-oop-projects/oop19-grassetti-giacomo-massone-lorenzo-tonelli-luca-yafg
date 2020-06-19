package controller.observable;

import java.util.ArrayList;
import java.util.List;

import view.gameview.GameView;

public abstract class ViewObservable<T> {

    private List<GameView<T>> gmviewList = new ArrayList<>();

    public void notifyObservers() {
        this.gmviewList.forEach(gv -> gv.update());
    }

    public void register(GameView<T> element) {
        this.gmviewList.add(element);
    }

    public void unregister(GameView<T> element) {
        this.gmviewList.remove(element);
    }
}
