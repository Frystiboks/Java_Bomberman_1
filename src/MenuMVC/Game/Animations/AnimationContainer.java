package MenuMVC.Game.Animations;

import java.util.ArrayList;
import java.util.Iterator;

import javafx.scene.canvas.GraphicsContext;

public class AnimationContainer<T extends Animatable> {
    private ArrayList<T> animationList = new ArrayList<>();



    public void add(T Animation){
        animationList.add(Animation);
    }

    public void tick(double dt){
        Iterator<T> iterator = animationList.iterator();

        while (iterator.hasNext()) {

            T animation = iterator.next();

            animation.tick(dt);

            if (!animation.isActive()) {
                iterator.remove();
            }
        }
    }

    public void renderAnimation(GraphicsContext gc, double dt){
        for (T animation : animationList) {
            animation.renderAnimation(gc, dt);
        }
    }
}
