import MenuMVC.MenuController;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;


public class App extends Application{
    MenuController controller;
    public static void main(String[] args) throws Exception {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        // Give the scene some root, width and height
        // Perhaps create a class that builds the root for you
        int width = 650;
        int height = 600;


        Scene scene = new Scene(new Group(), width, height);
        controller = new MenuController(scene);
        Region ROOT = controller.getView();

        scene.setRoot(ROOT);
        // Put a title on the window
        stage.setTitle("Bomberman");
        stage.setScene(scene);
        stage.show();
        
    }


    @Override
    public void stop() {
        controller.close();
    }
}
