/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapp;

/**
 *
 * @author snowk
 */
import java.util.*;
import javax.swing.*;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;
import java.io.FileWriter;
import java.io.IOException;

public class Message {
    
    static String messageID;
    static String recipient;
    static String messageText;
    int messageNumber;
    static int totalNumMsg;
    
    static final int MAX = 200;
    static Message[] sentMessages = new Message[MAX];
    static Message[] disregardedMessages = new Message[MAX];
    static Message[] storedMessages = new Message[MAX];
    static String[] messageHashes = new String [MAX];
    static String[] messageIDs = new String[MAX];
    
    static int sentCount = 0;
    static int storedCount = 0;
    static int disregardedCount = 0;
//======================================================================================================================================================
public boolean checkMessageID(){
    return messageID.length()==10;
}
//======================================================================================================================================================
public boolean checkRecipientCell(){
    return recipient.startsWith("+27") && recipient.length() <= 13;
}
//======================================================================================================================================================
public String createMessageHash(){
    String firstWord = "";
    String lastWord = "";
    
    if(!messageText.trim().isEmpty()){
    // Only one word in the message 
        int firstSpace = messageText.indexOf(" ");
        int lastSpace = messageText.lastIndexOf(" ");
            if(firstSpace == -1){
            // only one word in the message 
                firstWord = messageText;
                lastWord = messageText;
            }else{
            // Extract the first word 
                firstWord = messageText.substring(0,firstSpace);
            // Extract the last word 
                lastWord  = messageText.substring(lastSpace + 1 );
            }
        }
    return messageID.substring(0,2) + ":" + messageNumber + " " + firstWord.toUpperCase() + " " + lastWord.toUpperCase();
}
//======================================================================================================================================================
public String SentMessage(){
    String[] choices = {"Send", "Store", "Disregard"};
    int options = JOptionPane.showOptionDialog(null, " Choose an option"," Message option", 
            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, choices, choices[0]);
    if(options == 0){
        return "Send";
    }else if(options == 1){
        return "Store";
    }else{
        return "Disregard";
    }
}
//======================================================================================================================================================
public String printMessage(){
String messageDetails = " Message ID: " + this.messageID +
            " \nHash: " + this.createMessageHash() + 
            " \nRecipient: " + this.recipient + 
            " \nMessage: " + this.messageText;
    JOptionPane.showMessageDialog(null, messageDetails, "Message Details", JOptionPane.INFORMATION_MESSAGE);
    return messageDetails;
}    
//======================================================================================================================================================
public static int returnTotalMessages(){
    return totalNumMsg;
}
//======================================================================================================================================================
public String generateMessageID (){
    Random random = new Random(); //instance, object will generate random num.
    StringBuilder sb = new StringBuilder(); //
    
    sb.append(random.nextInt(9) + 1);// First digit between 1-9 not 0
    for(int i = 0; i < 9; i++){
        sb.append(random.nextInt(10)); // Remaining digits between 0-9
    }
    return sb.toString();
}
//======================================================================================================================================================
public JSONObject toJsonObeject(){
    JSONObject obj = new JSONObject();
    obj.put("messageID", messageID);
    obj.put("recipient", recipient);
    obj.put("messageText", messageText);
    obj.put("messageNumber", messageNumber);
    return obj;
}
//======================================================================================================================================================
public static void saveMessagesToFile(String filename) {
    JSONArray messageArray = new JSONArray();
    for (int i = 0;i <sentCount; i++) {
        messageArray.add(sentMessages[i].toJsonObeject());
    }

    try (FileWriter file = new FileWriter(filename)) {
        file.write(messageArray.toJSONString());
        file.flush();
        JOptionPane.showMessageDialog(null, "Messages saved to " + filename);
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Failed to save messages: " + e.getMessage());
    }
}
//======================================================================================================================================================
public static void saveStoredMessagesToFile(String filename) {
    JSONArray messageArray = new JSONArray();
    for (int i = 0; i < storedCount; i++) {
        messageArray.add(storedMessages[i].toJsonObeject());
    }

    try (FileWriter file = new FileWriter(filename)) {
        file.write(messageArray.toJSONString());
        file.flush();
        JOptionPane.showMessageDialog(null, "Stored messages saved to " + filename);
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Failed to save stored messages: " + e.getMessage());
    }
}
//======================================================================================================================================================
public static void runMessages(){
JOptionPane.showMessageDialog(null, "WELCOME TO QUICKCHAT");

    while (true) {
        String menu = JOptionPane.showInputDialog(
            "Choose an option:\n1) Send Messages.\n2) Show recently sent messages.\n3) Quit.");

        if (menu == null || (!menu.equals("1") && !menu.equals("2") && !menu.equals("3"))) {
            JOptionPane.showMessageDialog(null, "Please select a valid option.");
            continue;
        }
        if (menu.equals("1")) {
            int maxMessages = Integer.parseInt(JOptionPane.showInputDialog("How many messages do you want to send?"));
            int messageCount = 0;
            
            // Ask for recipient once
            recipient = JOptionPane.showInputDialog("Enter recipient number (+27 format, 10 characters):");
            Message tempMsg = new Message();
            tempMsg.recipient = recipient;

            if (!tempMsg.checkRecipientCell()) {
                JOptionPane.showMessageDialog(null, "Invalid cellphone number.");
                continue;
            }

         while (messageCount < maxMessages) {
            Message msg = new Message();
            msg.recipient = recipient;

            messageText = JOptionPane.showInputDialog("Enter your message (max 250 characters):");

        if (messageText == null || messageText.length() > 250) {
                JOptionPane.showMessageDialog(null, "Please enter a message of less than 250 characters.");
                continue;
            }

            msg.messageText = messageText;
            msg.messageID = msg.generateMessageID();
            msg.messageNumber = ++totalNumMsg;

        if (!msg.checkMessageID()) {
                JOptionPane.showMessageDialog(null, "Invalid message ID.");
                continue;
            }

            String selection = msg.SentMessage();

        if (selection.equals("Send")) {
                sentMessages[sentCount] = msg;
                messageHashes[sentCount] = msg.createMessageHash();
                messageIDs[sentCount] = msg.messageID;
                sentCount++;
                JOptionPane.showMessageDialog(null, "Message sent");
                msg.printMessage();
                saveMessagesToFile("message.json");

        } else if (selection.equals("Store")) {
                storedMessages[storedCount] = msg;
                storedCount++;
                JOptionPane.showMessageDialog(null, "Message stored.");
                msg.printMessage();
                saveStoredMessagesToFile("messages stored.json");

        } else if (selection.equals("Disregard")) {
                disregardedMessages[disregardedCount] = msg;
                disregardedCount++;
                JOptionPane.showMessageDialog(null, "Message disregarded.");
            }


            messageCount++;
            JOptionPane.showMessageDialog(null, "Total messages created: " + messageCount);
        }
                
        } else if (menu.equals("2")) {
            String selected = JOptionPane.showInputDialog("Choose an option:\n" +
                "a) Display sender and recipient of all sent messages\n" +
                "b) Display the longest sent message\n" +
                "c) Search for a message ID and display recipient/message\n" +
                "d) Search messages by recipient\n" +
                "e) Delete a message using the message hash\n" +
                "f) Display a full report of all sent messages\n" +
                "g) Back to main menu");
            
            if(selected.startsWith("a")){
                StringBuilder output = new StringBuilder();
                for(int i =0; i< sentCount; i++){
                output.append("Sender: You, Recipient: ").append(sentMessages[i].recipient).append("\n");
            }
                if(output.length() > 0){
                    JOptionPane.showMessageDialog(null, output.toString());
                }else{
                    JOptionPane.showMessageDialog(null, "No sent messages.");
                }
                
            }else if(selected.startsWith("b")){
                int maxLen = 0;
                int idx = -1;
                for(int i=0; i< sentCount; i++){
                    if(sentMessages[i].messageText.length() > maxLen){
                        maxLen = sentMessages[i].messageText.length();
                        idx = i;
                    }
                }
                JOptionPane.showMessageDialog(null, "Longest message:\n" + sentMessages[idx].messageText);
                
            }else if(selected.startsWith("c")){
                String searchID = JOptionPane.showInputDialog("Enter message ID:");
                boolean foundID = false;
                for(int i =0; i< sentCount; i++){
                    if(messageIDs[i].equals(searchID)){
                        JOptionPane.showMessageDialog(null, "Recipient:" + sentMessages[i].recipient + "\nMessage:" + sentMessages[i].messageText);
                        foundID = true;
                        break;
                  }
                }
                if(!foundID)
                    JOptionPane.showMessageDialog(null, "MessageID not found.");
                
            }else if(selected.startsWith("d")){
                String rcp = JOptionPane.showInputDialog("Enter recipient.");
                StringBuilder match = new StringBuilder();
                for(int i=0; i < sentCount; i++){
                    if(sentMessages[i].recipient.equals(rcp)){
                        match.append(sentMessages[i].printMessage()).append("\n\n");
                    }
                }
                if (match.length()> 0) {
                    JOptionPane.showMessageDialog(null, match.toString());
                }else{
                    JOptionPane.showMessageDialog(null, "No matches found.");
                }
               
            }else if(selected.startsWith("e")){
                String hash = JOptionPane.showInputDialog("Enter message hash to delete:");
                boolean removedMessage = false;
                for(int i =0; i < sentCount; i++){
                 if(messageHashes[i].equals(hash)){
                    for(int j =i; j < sentCount -1; j++){
                        sentMessages[j] = sentMessages[j + 1];
                        messageIDs[j] = messageIDs[j + 1];
                        messageHashes[j] = messageHashes[j + 1];
                    }
                    sentCount--;
                    JOptionPane.showMessageDialog(null, "Message deleted.");
                    removedMessage = true;
                    break;
                }
            }
                    if (!removedMessage) {
                    JOptionPane.showMessageDialog(null, "Hash not found.");
                }
            }else if(selected.startsWith("f")){
                StringBuilder report = new StringBuilder();
                for (int i = 0; i < sentCount; i++){
                    report.append("Sent Messages report ").append(i + 1).append(":\n");
                    report.append("MessageID: ").append(messageIDs[i]).append(":\n");
                    report.append("Message Hash: ").append(messageHashes[i]).append(":\n");
                    report.append("Recipient: ").append(sentMessages[i].recipient).append(":\n");
                    report.append("Message: ").append(sentMessages[i].messageText).append(":\n");
                }
                if(report.length() > 0){
                    JOptionPane.showMessageDialog(null, report.toString());
                }else{
                    JOptionPane.showMessageDialog(null, "No messages sent.");
                }   
            }else if(selected.startsWith("g")){
                if(selected ==null){
                    break;    
                }
            }
            
        } else if (menu.equals("3")) {
            JOptionPane.showMessageDialog(null, "Exiting QuickChat.");
            break;
        }
    }
}
}
//======================================================================================================================================================

