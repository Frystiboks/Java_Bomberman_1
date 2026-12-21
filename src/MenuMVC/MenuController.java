package MenuMVC;

import MenuMVC.ChatMVC.ChatController;
import MenuMVC.MainMenuMVC.MainMenuController;
import MenuMVC.SettingsMVC.SettingsController;
import javafx.scene.Scene;
import javafx.scene.layout.Region;

public class MenuController {
    
    private MenuViewBuilder view;
    private MenuModel menuModel;
    private SettingsController settings;
    private MainMenuController mainMenu;
    private ChatController chat;
    private Runnable getMainMenu;
    //private CanvasController canvas;
    
    /**
     * Initializes the menu controller
     * @param scene used for dummy purposes for the play button
     */
    public MenuController(Scene scene){
        this.menuModel = new MenuModel();
        this.mainMenu = new MainMenuController(
            () -> setMenu(settings.getView()),
            () -> setMenu(chat.getView()),
            () -> setMenu(menuModel.game.getCanvasView()),
            () -> menuModel.game.setUpGame());
        this.view = new MenuViewBuilder(menuModel, mainMenu.getView(), x -> setMenu(x));
        this.settings = new SettingsController(
            this::setBg,
            () -> setMenu(mainMenu.getView()),
            this::setArena
        );
        this.chat = new ChatController(
            () -> setMenu(mainMenu.getView()),
            x -> setMenu(x));
        
        menuModel.game.setMainMenu(() -> setMenu(mainMenu.getView()));

    }
    
    /**
     * Builds the view of the overal background region and returns it
     * @return the background region.
     */
    public Region getView(){
        return view.build();
    };

    /**
     * sets the background image by selecting it from a list of backgrounds.
     * @param n integer from 0 to 2
     */
    public void setBg(int n){
        if (n <= 2 && n >= 0 ){
        view.setBg(menuModel.bg[n]);
        }
    }

    public void setArena(int n){
        if (n <= 2 && n >= 0 ){
            menuModel.game.setArena(n);
        }
    }

    public void close(){
        chat.close();
    }

    /**
     * sets the menu region to the region in the parameter
     * @param region that replaces the menu
     */
    public void setMenu(Region region){
        menuModel.menu.set(region);
    }
}
