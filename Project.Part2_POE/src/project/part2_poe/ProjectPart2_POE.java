/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project.part2_poe;

/**
 *
 * @author THABISO TJALE
 */
import java.util.Random;
import java.util.Scanner;

public class ProjectPart2_POE {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Login login = new Login();

        while (true) {

            // Main Menu
            System.out.println("\n===== QUICKCHAT MENU =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Send Message");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // REGISTER
                case 1:

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Surname: ");
                    String surname = scanner.nextLine();

                    System.out.print("Enter Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String password = scanner.nextLine();

                    System.out.print("Enter Cell Number (+27...): ");
                    String cell = scanner.nextLine();

                    String registrationMessage =
                            login.registerUser(username, password, cell);

                    System.out.println(registrationMessage);

                    break;

                // LOGIN
                case 2:

                    System.out.print("Enter Username: ");
                    String loginUser = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPass = scanner.nextLine();

                    String loginStatus =
                            login.returnLoginStatus(loginUser, loginPass);

                    System.out.println(loginStatus);

                    break;

                // SEND MESSAGE
                case 3:

                    System.out.print("Enter recipient cell number: ");
                    String recipient = scanner.nextLine();

                    System.out.print("Enter your message: ");
                    String text = scanner.nextLine();

                    // Create Message Object
                    Message msg = new Message(recipient, text);

                    // Validate Recipient
                    System.out.println(msg.checkRecipientCell());

                    // Validate Message Length
                    System.out.println(msg.checkMessageLength());

                    // Validate Message ID
                    if (msg.checkMessageID()) {
                        System.out.println("Message ID captured successfully.");
                    } else {
                        System.out.println("Invalid Message ID.");
                    }

                    // Create Message Hash
                    System.out.println("Message Hash: "
                            + msg.createMessageHash());

                    // Message Options
                    System.out.println("\nChoose an option:");
                    System.out.println("1. Send Message");
                    System.out.println("2. Disregard Message");
                    System.out.println("3. Store Message");

                    int option = scanner.nextInt();
                    scanner.nextLine();

                    String result = "";

                    switch (option) {

                        case 1:
                            result = msg.sentMessage("send message");
                            break;

                        case 2:
                            result = msg.sentMessage("disregard message");
                            break;

                        case 3:
                            result = msg.sentMessage("store message");
                            break;

                        default:
                            result = "Invalid option selected.";
                    }

                    System.out.println(result);

                    break;

                // EXIT
                case 4:

                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:

                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}

// ================= LOGIN CLASS =================

class Login {

    private String storedUsername;
    private String storedPassword;
    private String storedCell;

    // Username Validation
    public boolean checkUserName(String username) {

        return username.contains("_") && username.length() <= 5;
    }

    // Password Validation
    public boolean checkPasswordComplexity(String password) {

        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {

            if (Character.isUpperCase(c)) {
                hasCapital = true; 
            }

            if (Character.isDigit(c)) {
                hasNumber = true;
            }

            if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }

        return password.length() >= 8
                && hasCapital
                && hasNumber
                && hasSpecial;
    }

    // Cell Validation
    public boolean checkCellPhoneNumber(String cell) {

        return cell.startsWith("+27") && cell.length() == 12;
    }

    // Register User
    public String registerUser(String username,
                               String password,
                               String cell) {

        if (!checkUserName(username)) {

            return "Username is not correctly formatted.\n"
                    + "Username must contain an underscore "
                    + "and be no more than 5 characters.";
        }

        if (!checkPasswordComplexity(password)) {

            return "Password is not correctly formatted.\n"
                    + "Password must contain:\n"
                    + "- 8 characters\n"
                    + "- Capital letter\n"
                    + "- Number\n"
                    + "- Special character";
        }

        if (!checkCellPhoneNumber(cell)) {

            return "Cell phone number incorrectly formatted.";
        }

        storedUsername = username;
        storedPassword = password;
        storedCell = cell;

        return "User registered successfully.";
    }

    // Login User
    public boolean loginUser(String username, String password) {

        return username.equals(storedUsername)
                && password.equals(storedPassword);
    }

    // Login Status
    public String returnLoginStatus(String username,
                                    String password) {

        if (loginUser(username, password)) {

            return "Welcome " + username
                    + ", it is great to see you again.";
        }

        return "Username or password incorrect, "
                + "please try again.";
    }
}

// ================= MESSAGE CLASS =================

class Message {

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

        Random rand = new Random();

        return String.valueOf(
                100000000 + rand.nextInt(900000000)
        );
    }

    // Validate Message ID
    public boolean checkMessageID() {

        return messageID != null
                && messageID.length() <= 10;
    }

    // Validate Recipient Number
    public String checkRecipientCell() {

        if (recipientCell != null
                && recipientCell.startsWith("0")
                && recipientCell.length() <= 10) {

            return "Cell phone number successfully captured.";
        }

        return "Cell phone number incorrectly formatted.";
    }

    // Validate Message Length
    public String checkMessageLength() {

        if (message.length() <= 250) {

            return "Message ready to send.";
        }

        int over = message.length() - 250;

        return "Message exceeds 250 characters by "
                + over + " characters.";
    }

    // Create Message Hash
    public String createMessageHash() {

        String first2;

        if (message.length() >= 2) {

            first2 = message.substring(0, 2).toUpperCase();

        } else {

            first2 = message.toUpperCase();
        }

        String[] words = message.split(" ");

        String lastWord =
                words[words.length - 1].toUpperCase();

        messageHash = "00:0" + first2 + lastWord;

        return messageHash;
    }

    // Send / Store / Delete Message
    public String sentMessage(String choice) {

        switch (choice.toLowerCase()) {

            case "send message":
                return "Message successfully sent.";

            case "disregard message":
                return "Message deleted.";

            case "store message":
                return "Message successfully stored.";

            default:
                return "Invalid option.";
        }
    }

    // Getters
    public String getMessageID() {

        return messageID;
    }

    public String getMessageHash() {

        return messageHash;
    }
}