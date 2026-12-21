package MenuMVC.ChatMVC;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.function.Consumer;

import MenuMVC.Game.Utilities.Client;
import javafx.beans.property.StringProperty;
import javafx.scene.layout.Region;

public class ChatController {
    private ChatModel model;
    private ChatViewBuilder view;
    private final Consumer<Region> setChat;
    private Client client;
    /**
     * Initializes the controller
     * @param setMenu sets the desired view for the back button
     */
    public ChatController(Runnable setMenu, Consumer<Region> setChat){
        model = new ChatModel();
        view = new ChatViewBuilder(
        setMenu,
        model.chatUsers,
        this::chatClientSetup);

        this.setChat = setChat;
    }

    private void chatClientSetup(String[] connInfo) throws UnknownHostException, IOException, ClassNotFoundException{
        //model.chatUsers.add(connInfo[0]);
        model.chatUsers.clear();
        model.messages.clear();
        Client client = new Client(connInfo, model.chatUsers, x -> addMessage(x));
        client.start();
        setChat.accept(
            view.buildChat((x -> {
            try {
                client.sendMsg(x);
            } catch (IOException e) {
                
                e.printStackTrace();
            }}),
            (message, type) -> {
                try {
                    client.sendMsg(message, type);
                } catch (IOException e) {
                    
                    e.printStackTrace();
                }
            })
        );
    }

    /**
     * Builds the view of the chat menu and returns it
     * @return the chat region.
     */
    public Region getView(){
        return view.build();
    }

    public void close() {
        if (client != null) {
            client.close();
        }
    }

    public void addMessage(StringProperty message) {
        model.messages.add(message);
        view.displayMessage(message);
    }
}
