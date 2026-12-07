package MenuMVC.ChatMVC;


import java.util.function.BiConsumer;
import java.util.function.Consumer;

import MenuMVC.Game.Utilities.ChatSetup;
import MenuMVC.Game.Utilities.MessageType;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ChatViewBuilder {
    private Runnable setMenu;
    private VBox chatLog;
    private ObservableList<StringProperty> messages;
    private ListProperty<String> usernames;
    //private Consumer<String[]> setChat;
    private ChatSetup setChat;
    
    /**
     * constructor for the chat view builder
     * @param setMenu sets the desired region as the displayed menu
     * @param messages log of all the messages
     * @param usernames list of all the usernames
     */
    public ChatViewBuilder(Runnable setMenu, ObservableList<StringProperty> messages, ListProperty<String> usernames, ChatSetup setChat){
        this.setMenu = setMenu;
        this.usernames = usernames;
        this.messages = messages;
        this.setChat = setChat;
        //chatLog = new VBox(10);
    }

    /**
     * Builds the chat menu
     * @return a region containing the login menu for the chat
     */

    public Region build(){
    StackPane root = new StackPane();
    chatLog = new VBox(10);

    TextField username = new TextField();
    username.setPromptText("Username");
    username.setPrefWidth(180);

    TextField address = new TextField();
    address.setPromptText("Address");
    address.setPrefWidth(180);
    
    TextField port = new TextField();
    port.setPromptText("Port");
    port.setPrefWidth(180);

    Button confirm = new Button("Confirm");
    Label errorLabel = new Label("");
    errorLabel.setStyle("-fx-text-fill: red;");

    confirm.setOnAction(_ -> {
        try {
             System.out.println("Before setChat");
            String[] fields = {username.getText(), address.getText(), port.getText()};
            setChat.accept(fields);
             System.out.println("After setChat");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("CAUGHT IN CONFIRM BUTTON!");
            errorLabel.setText("Could not connect to server!");
        }
    });
    
    Button back = new Button("Back");
    back.setOnAction(_ -> setMenu.run());

    VBox usernameBox = new VBox(10);
    usernameBox.setAlignment(Pos.CENTER);
    usernameBox.setPadding(new Insets(20));
    usernameBox.setStyle("-fx-background-color: gray;");
    usernameBox.getChildren().addAll(errorLabel, username, address, port, confirm, back);

    root.getChildren().add(usernameBox);

    return root;
}

    public Region buildChat(Consumer<String> sendMessage, BiConsumer<String, MessageType> closeClient) {
        BorderPane bp = new BorderPane();
        VBox chatContainer = new VBox(10);
        VBox userWrapper = buildUserLog();
        VBox chatWrapper = buildChatLog();
        //for (int i = 0; i < messages.size(); i++) {
        //    setMessages(messages.get(i));
        //}

        HBox userChatContainer = new HBox(10);
        userChatContainer.setAlignment(Pos.CENTER);
        userChatContainer.getChildren().addAll(userWrapper, chatWrapper);

        TextField input = new TextField();
        Button send = new Button("Send");
        send.setOnAction(_ -> {
            //addMessage(new SimpleStringProperty(input.getText()));
            sendMessage.accept(input.getText());
        });
        HBox inputBox = new HBox(10, input, send);
        inputBox.setAlignment(Pos.CENTER);

        chatContainer.getChildren().addAll(userChatContainer, inputBox);
        bp.setCenter(chatContainer);

        Button back = new Button("Back");
        back.setOnAction(_ -> {
            setMenu.run();
            closeClient.accept("EXIT", MessageType.EXIT);
        });
        bp.setBottom(back);
        return bp;
    }

private VBox buildChatLog(){
    VBox chatWrapper = new VBox(10);
    ScrollPane chatScrollPane = new ScrollPane();
    //chatLog.getChildren().clear();
    chatLog.setStyle("-fx-background-color: white;");
    chatLog.setPadding(new Insets(10));
    chatLog.setPrefSize(230, 300);
    chatScrollPane.setContent(chatLog);

    Label chatLabel = new Label("Chat Log");
    chatLabel.setStyle(
            "-fx-font-family: 'Arial';" +
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );
    chatWrapper.getChildren().addAll(chatLabel, chatScrollPane);
    return chatWrapper;
}

private VBox buildUserLog(){
    VBox userWrapper = new VBox(10);
    ListView<String> userListView = new ListView<>();
    userListView.setItems(usernames.get());
    VBox userList = new VBox(200);
    userList.setStyle("-fx-background-color: white;");
    userList.setPadding(new Insets(10));
    userList.setPrefSize(230, 300);
    userList.getChildren().add(userListView);

    Label userLabel = new Label("User List");
    userLabel.setStyle(
        "-fx-font-family: 'Arial';" +
        "-fx-font-size: 20px;" +
        "-fx-font-weight: bold;" +
        "-fx-text-fill: white;"
        );

    userWrapper.getChildren().addAll(userLabel, userList);
    return userWrapper;
}

private void setMessages(StringProperty message){
    Label label = new Label();

    label.textProperty().bind(message);

    chatLog.getChildren().add(label);
}

public void addMessage(StringProperty message) {
    Label label = new Label();

    label.textProperty().bind(message);

    chatLog.getChildren().add(label);
    messages.add(message);
}


}
