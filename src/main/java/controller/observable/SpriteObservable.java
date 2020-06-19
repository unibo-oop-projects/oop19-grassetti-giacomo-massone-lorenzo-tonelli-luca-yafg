package controller.observable;

import view.gamefield.Sprite;

public class SpriteObservable<T> extends ViewObservable<T> {

    private Sprite sprite;

    public SpriteObservable(Sprite sprite) {
        this.sprite = sprite;
    }

    public void changeSprite(Sprite sprite) {
        if(!this.sprite.equals(sprite)) {
            this.sprite = sprite;
            this.notifyObservers();
        }
    }
}
