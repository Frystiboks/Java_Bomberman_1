package MenuMVC.Game.Utilities;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class ImageStride {
    private Image[] images;
    private double time;
    private double timePerImage;
    private boolean isLooping;
    private boolean finished = false;
    private int index;

    public ImageStride(double timePerImage, Image[] images, boolean isLooping) {
        this.timePerImage = timePerImage;
        this.time = 0;
        this.images = images;
        this.isLooping = isLooping;
    }


    public void render(GraphicsContext gc, double x, double y, double width, double height, double dt){
        time += dt;
        while (time >= timePerImage) {
            time -= timePerImage;

            if (index < images.length - 1) {
                index++;
            } else if (isLooping) {
                index = 0;
            } else {
                finished = true;
                break;
            }
        }
        gc.drawImage(images[index], x, y, width, height);
    }

    public boolean isFinished(){
            return finished;
    }

    public Image getImage(){
        return images[index];
    }

}
