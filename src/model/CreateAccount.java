package model;

// CreateAccount.java
// Represents a simple account creation form where user enters basic details

import java.time.LocalDate;
import java.util.Scanner;

public class CreateAccount {

    // ------------------ User Fields ------------------
    String customerName;      // Stores customer's full name
    LocalDate dateOfBirth;    // Stores DOB in LocalDate format (YYYY-MM-DD)
    long phoneNumber;         // Stores user's phone number



    Scanner scanner;          // Scanner to take console input

    // Constructor - initializes scanner object
    public CreateAccount() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Takes input from user such as Name, DOB & Phone Number
     * and stores inside object fields.
     */
    public void inputDetails() {

        System.out.println("\n===============================");
        System.out.println("     🏦 Create Bank Account");
        System.out.println("===============================\n");

        // Name input
        System.out.print("👤 Enter your Name        : ");
        this.customerName = scanner.nextLine();

        // Taking DOB step by step
        System.out.println("\n📅 Enter Date of Birth:");
        System.out.print("   Year  (YYYY) : ");
        int year = scanner.nextInt();

        System.out.print("   Month (1-12) : ");
        int month = scanner.nextInt();

        System.out.print("   Day   (1-31) : ");
        int day = scanner.nextInt();

        this.dateOfBirth = LocalDate.of(year, month, day);

        // Phone Number
        System.out.print("\n📞 Enter your Phone Number : ");
        this.phoneNumber = scanner.nextLong();

        System.out.println("\n-----------------------------------");
        System.out.println("✔ Account information captured!");
        System.out.println("-----------------------------------\n");
    }

    /**
     * Displays the stored user details in clean format
     */
    public void displayDetails(){
        System.out.println("\n============ ACCOUNT DETAILS ============");
        System.out.println("👤 Name          : " + customerName);
        System.out.println("📅 Date of Birth : " + dateOfBirth);
        System.out.println("📞 Phone Number  : " + phoneNumber);
        System.out.println("==========================================\n");
    }

    /**
     * Displays the stored user details in clean format
     */



}

