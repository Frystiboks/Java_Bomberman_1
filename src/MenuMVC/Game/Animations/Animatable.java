package MenuMVC.Game.Animations;

import javafx.scene.canvas.GraphicsContext;

public interface Animatable {

    /**
     * Advances this animations timer by delta time
     */
    public void tick(double dt);

    /**
     * Tells the game loop whether this animation is active
     */
    public boolean isActive();

    /**
     * Renders the animation while it is active
     */
    public void renderAnimation(GraphicsContext gc, double dt);
}
