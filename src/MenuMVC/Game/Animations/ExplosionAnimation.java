package MenuMVC.Game.Animations;

import MenuMVC.Game.GameModel;
import MenuMVC.Game.Utilities.ImageStride;
import javafx.scene.canvas.GraphicsContext;

public class ExplosionAnimation implements Animatable{
    private double timerRemaining;
    private ImageStride animation;
    private double x;
    private double y;
    private double width;
    private double height;

    public ExplosionAnimation(double x, double y, double width, double height){
        this.timerRemaining = 2;
        animation = new ImageStride(timerRemaining/GameModel.explosion.length, GameModel.explosion, false);
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void tick(double dt) {
        timerRemaining += -dt;
    }

    @Override
    public boolean isActive() {
        if (timerRemaining <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public void renderAnimation(GraphicsContext gc, double dt) {
        animation.render(gc, x, y, width, height, dt);
    }
}
