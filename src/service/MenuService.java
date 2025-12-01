package service;

import model.CreateAccount;
import java.util.Scanner;

/**
 * Handles menu options and service operations for the banking system.
 */
public class MenuService {

    private final Scanner scan = new Scanner(System.in);
    private final CreateAccount user = new CreateAccount(); // Account instance for user

    /**
     * Displays the main menu and handles user selection.
     */
    public void menuService() {

        System.out.println("\n===============================");
        System.out.println("         🏦 Main Menu");
        System.out.println("===============================");
        System.out.println("1. Create Bank Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Exit");
        System.out.print("\nEnter your choice: ");

        int choice = scan.nextInt();

        switch (choice) {
            case 1:
                user.inputDetails();   // Collect user info
                services();             // Go to next menu
                break;
            case 2:

            case 3:
                System.out.println("\n🔚 Exiting Application...");
                System.exit(0);

            default:
                System.out.println("\n❌ Invalid Input! Try Again...");
                menuService();  // return user back to menu
        }
    }

    /**
     * Displays service options after account creation.
     */
    public void services() {

        System.out.println("\n===============================");
        System.out.println("   🤔 What would you like to do?");
        System.out.println("===============================");
        System.out.println("1. Display Account Information");
        System.out.println("2. Return to Main Menu");
        System.out.println("3. Exit");
        System.out.print("\nEnter your choice: ");

        int serviceChoice = scan.nextInt();

        switch (serviceChoice) {
            case 1:
                user.displayDetails();
                services(); // Return back to service menu
                break;

            case 2:
                menuService();
                break;

            case 3:
                System.out.println("\n🔚 Application Closed.");
                System.exit(0);

            default:
                System.out.println("\n❌ Invalid Input! Try Again...");
                services();
        }
    }
}
