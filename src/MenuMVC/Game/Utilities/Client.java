package MenuMVC.Game.Utilities;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.List;
import java.util.function.Consumer;
import javafx.application.Platform;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Client {

    private String name;
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream  in;
    private final Consumer<StringProperty> sendMessage;
    private ListProperty<String> usernames;

    //public static void main(String[] args) throws IOException, ClassNotFoundException {
    //    new Client("client").start();
    //}

    public Client(String[] connInfo, ListProperty<String> usernames, Consumer<StringProperty> sendMessage) throws UnknownHostException, IOException{
        this.name = connInfo[0];
        this.socket = new Socket(connInfo[1], Integer.valueOf(connInfo[2]));
        //this.socket = new Socket("localhost", 8888);
        this.out = new ObjectOutputStream(socket.getOutputStream());
        this.in  = new ObjectInputStream(socket.getInputStream());
        this.sendMessage = sendMessage;
        this.usernames = usernames;
    }


    public void start() throws IOException, ClassNotFoundException {


        List<String> userLog = (List<String>) in.readObject();
        for (String user : userLog) {
           usernames.add(user);
        }

        List<Message> messageLog = (List<Message>) in.readObject();
        for (Message message : messageLog) {
            System.out.println("server received msg: " + message.payLoad + " from: " + message.sender);
            if (message.command == MessageType.BROADCAST) {
                sendMessage.accept(new SimpleStringProperty(message.sender + ": " + message.payLoad));    
            }
            
        }
        sendMsg(name + " has joined", MessageType.JOIN);
        System.out.println("connection established, waiting for msg");
        
        // listener thread that receives messages from the server
        Thread receiver = new Thread(() -> {while (!socket.isClosed()) {
            try {
                Message receivedmsg = (Message)in.readObject();
                if (receivedmsg.command == MessageType.BROADCAST) {
                    Platform.runLater(() ->
                    sendMessage.accept(new SimpleStringProperty(receivedmsg.sender + ": " + receivedmsg.payLoad))
                    );
                }
                else if (receivedmsg.command == MessageType.JOIN) {
                    Platform.runLater(() ->
                    usernames.add(receivedmsg.sender)
                    );
                }
                else if (receivedmsg.command == MessageType.EXIT) {
                    Platform.runLater(() ->
                    usernames.remove(receivedmsg.sender)
                    );
                }
                System.out.println("server received msg: " + receivedmsg.payLoad + " from: " + receivedmsg.sender);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                try {
                    socket.close();
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
                e.printStackTrace();
            }   
        }});
        receiver.start();
        //socket.close();
    }

/**
 * sends a message to the server
 * @param payLoad the string content being sent
 * @param type  what type of message being sent
 * @throws IOException
 */
    public void sendMsg(String payLoad, MessageType type) throws IOException{
        if (type == MessageType.EXIT) {
            out.writeObject(new Message(payLoad, name, MessageType.EXIT));
            socket.close();
            System.out.println("system exited");
            return;
        }
        else if (type == MessageType.JOIN) {
            out.writeObject(new Message(payLoad, name, MessageType.JOIN));
        };
    }

    public void sendMsg(String payLoad) throws IOException{
        out.writeObject(new Message(payLoad, name, MessageType.BROADCAST));
    }

    public void close() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
    }
}
}
