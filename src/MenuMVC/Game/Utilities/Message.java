package MenuMVC.Game.Utilities;

import java.io.Serializable;

public class Message implements Serializable{
    public String payLoad;
    public String sender;
    public MessageType command;

    public Message(String payLoad, String sender, MessageType command){
        this.payLoad = payLoad;
        this.sender = sender;
        this.command = command;
    }
}
