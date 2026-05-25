/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.part2_poe;

/**
 *
 * @author THABISO TJALE
 */
import java.util.Random;
        
public class Message {
    
    private String messageID;
    private String recipientCell;
    private String message;
    private String messageHash;

    // Constructor
    public Message(String recipientCell, String message) {

        this.recipientCell = recipientCell;
        this.message = message;
        this.messageID = generateMessageID();
    }

    // Generate Random Message ID
    private String generateMessageID() {

        Random random = new Random();

        long number = 1000000000L
                + (long)(random.nextDouble() * 9000000000L);

        return String.valueOf(number);
    }

    // Check Message ID
    public boolean checkMessageID() {

        return messageID.length() == 10;
    }

    // Check Recipient Cell
    public String checkRecipientCell() {

        if (recipientCell.startsWith("+27")
                && recipientCell.length() <= 13) {

            return "Cell phone number successfully captured.";
        } else {

            return "Cell phone number is incorrectly formatted.";
        }
    }

    // Check Message Length
    public String checkMessageLength() {

        if (message.length() <= 250) {

            return "Message ready to send.";
        } else {

            int excess = message.length() - 250;

            return "Message exceeds 250 characters by "
                    + excess + " characters.";
        }
    }

    // Create Message Hash
    public String createMessageHash() {

        String[] words = message.split(" ");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        messageHash = messageID.substring(0, 2)
                + ":"
                + firstWord
                + lastWord;

        return messageHash;
    }

    // Send / Store / Disregard Message
    public String sentMessage(String action) {

        switch (action.toLowerCase()) {

            case "send message":
                return "Message successfully sent.";

            case "store message":
                return "Message successfully stored.";

            case "disregard message":
                return "Press 0 to delete message.";

            default:
                return "Invalid action.";
        }
    }
}

