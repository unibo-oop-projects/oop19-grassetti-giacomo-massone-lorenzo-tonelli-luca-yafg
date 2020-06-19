/**
 * This class represents a Shape to be drawn on a canvas in a specific position
 */
package view.gamefield;

import javafx.scene.canvas.GraphicsContext;

public abstract class Figure {

    private final GraphicsContext gc;

    public Figure(GraphicsContext gc) {
        this.gc = gc;
    }
    
    abstract public void drawOnCanvas();
    
    public GraphicsContext getGraphicsContext() {
        return this.gc;
    }
}
