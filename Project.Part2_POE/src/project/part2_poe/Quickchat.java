/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.part2_poe;

/**
 *
 * @author THABISO TJALE
 */
import java.util.Scanner;
public class Quickchat {
    

public class QuickChat {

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
    
}
