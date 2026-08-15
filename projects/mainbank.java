package projects;
// Display the Main Menu
// Read the user's choice
// Call methods from the Bank class
import java.util.Scanner;
public class mainbank {
    public static void main(String[] args) {
        // Scanner input = new Scanner(System.in);
        Bank meezan = new Bank();
        boolean running = true;
        while (running) {
            System.out.println("***************");
            System.out.println("BANKING PROGRAM");
            System.out.println("***************");
            System.out.println("1. Creat Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = Bank.input.nextInt();
            Bank.input.nextLine();
            switch (choice) {
                case 1:
                    meezan.CreateAccount();
                    break;
                case 2:
                    meezan.Login();
                    break;
                case 3:
                    // Exit();
                    running = false;
                    break;
            
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
        System.out.println("**************************");
        System.out.println("Thank you for using Meezan");
        System.out.println("**************************");
    }    
}
