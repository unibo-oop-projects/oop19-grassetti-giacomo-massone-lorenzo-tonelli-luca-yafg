<<<<<<< HEAD
/**
 * Represents {@link Sprite} objects that do not change their position during the course of the game like the
 * background, the floor or the health indicator.
 */

package view.gamefield;

import javafx.scene.image.Image;

public class FixedSprite extends Sprite {

    public FixedSprite(double x, double y, Image image) {
        super(x, y, image);
    }

    @Override
    public void setX(double x) { }

    @Override
    public void setY(double y) { }
}
=======
/**
 * Represents {@link Sprite} objects that do not change their position during the course of the game like the
 * background, the floor or the health indicator.
 */

package view.gamefield;

import javafx.scene.image.Image;

public class FixedSprite extends Sprite {

    public FixedSprite(double x, double y, Image image) {
        super(x, y, image);
    }

    @Override
    public void setX(double x) { }

    @Override
    public void setY(double y) { }
}
>>>>>>> origin/refactoring
