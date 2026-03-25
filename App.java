/**
 * Name: James Ash
 * Date: 03-25-2026
 * Assignment: 4.6 Performance Assessment - Account Balance Calculations
 *
 * Description:
 * This program simulates basic account balance management. The user enters
 * a starting balance and then repeatedly enters credits or debits.
 * A user-defined exception is thrown if a debit would cause the account
 * to go negative. 
 **/

import java.util.InputMismatchException;
import java.util.Scanner;

// User-defined exception class
class NegativeBalanceException extends Exception {
    public NegativeBalanceException(String message) {
        super(message);
    }
}

// Main application class
public class App {

    public static void main(String[] args) {

        // Scanner used to read user input from the keyboard
        Scanner scanner = new Scanner(System.in);

        // Variable to store the current account balance
        double balance = 0;

        // Print Header Statement
        System.out.println("\nJames Ash - Week 4 PA Account Balance Calculations.");

        // Prompt user for starting balance
        // Loop ensures user must enter a valid numeric value
    
        while (true) {
            try {
                System.out.print("Enter starting balance: ");
                balance = scanner.nextDouble();
                break; // exit loop once valid number is entered
            }
            catch (InputMismatchException e) {
                // Handle non-numeric starting balance input
                System.out.println("Exception: " + e);
                System.out.println("Error: Please enter a numeric value.");
                scanner.nextLine(); // clear invalid input from buffer
            }
        }
        
        // Main transaction loop
        
        while (true) {
            try {
                // Prompt for credit or debit
                System.out.print("\nEnter credit or debit (0 to quit): ");
                double amount = scanner.nextDouble();

                // Exit condition
                if (amount == 0) {
                    break;
                }

                // Check if transaction would cause negative balance
                if (balance + amount < 0) {
                    throw new NegativeBalanceException(
                        "Transaction denied: This debit would cause the account to go negative.");
                }

                // Valid transaction: update and display balance
                balance += amount;
                System.out.printf("Updated balance: $%.2f%n", balance);
            }
            
            // Catch and display user-defined exception
            catch (NegativeBalanceException e) {
                System.out.println("Exception: " + e.getMessage());
            }
            
            // Catch non-numeric input during transaction entry
            catch (InputMismatchException e) {
                System.out.println("Exception: " + e);
                System.out.println("Error: Please enter numeric values only.");
                scanner.nextLine(); // clear invalid input
            }
        }
        
        // Display final balance before program ends
        
        System.out.printf("Final balance: $%.2f%n", balance);

        // Close scanner to free system resources
        scanner.close();
    }
}