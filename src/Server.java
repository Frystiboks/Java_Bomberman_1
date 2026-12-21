import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import MenuMVC.Game.Utilities.Message;
import MenuMVC.Game.Utilities.MessageType;

public class Server {
    
    public static void main(String[] args) throws IOException {
        new Server().start();
    }

    List<Message> messageLog = Collections.synchronizedList(new ArrayList<>());
    List<Socket> sockets = Collections.synchronizedList(new ArrayList<>());
    List<ObjectOutputStream> outputs = Collections.synchronizedList(new ArrayList<>());
    List<String> userNames = Collections.synchronizedList(new ArrayList<>());

    /**
     * Starts the server on port 8888 binding it to the localhost interface
     * @throws IOException
     */
    public void start() throws IOException{
        ServerSocket serverSocket = new ServerSocket(8888);
        messageLog.add(new Message("Start of log", "Server", MessageType.BROADCAST));

        while (true) {
            Socket socket = serverSocket.accept();
            sockets.add(socket);
            Thread connection = new Thread(() -> {
                try {
                    con(socket);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            connection.start();
        }
    }

    /**
     * creates a connection loop for a new socket
     * @param socket socket from a newly created connection to the server
     * @throws IOException
     * @throws ClassNotFoundException
     */
    private void con(Socket socket) throws IOException, ClassNotFoundException{
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        outputs.add(out);
        ObjectInputStream  in  = new ObjectInputStream(socket.getInputStream());
        String name = "";
        sendUserLog(out);
        sendMsgLog(out);
        while (!socket.isClosed()) {
            try {
                Message msg = (Message)in.readObject();
                if (msg.command == MessageType.BROADCAST) {
                    sendMsg(msg);
                }
                else if(msg.command == MessageType.JOIN){
                    name = msg.sender;
                    userNames.add(name);
                    sendMsg(msg);
                    System.out.println("user joined");
                }
                else if (msg.command == MessageType.EXIT) {
                    sendMsg(msg);
                    System.out.println("user left");
                    userNames.remove(name);
                    sockets.remove(socket);
                    outputs.remove(out);
                    socket.close();
                } 
                System.out.println("Received message: " + msg.payLoad + " : from: " + msg.sender);
            } catch (IOException e) {
                sockets.remove(socket);
                outputs.remove(out);
                userNames.remove(name);
                socket.close();
                e.printStackTrace();
                System.out.println("socket terminated");
            }
        }
    }

    private void sendMsg(Message msg) throws IOException{
        synchronized(outputs){
            for (ObjectOutputStream out : outputs) {
                out.writeObject(msg);
            }
        }
            messageLog.add(msg);
            if (messageLog.size() > 20) {
                messageLog.removeFirst();    
            }
        
    }

    private void sendMsgLog(ObjectOutputStream out) throws IOException{
        synchronized(messageLog){
            out.writeObject(messageLog);
        }
    }

    private void sendUserLog(ObjectOutputStream out) throws IOException{
        synchronized(userNames){
            out.writeObject(userNames);
        }
    }

}
