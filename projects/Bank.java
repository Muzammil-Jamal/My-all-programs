package projects;
    import java.util.ArrayList;
// declare variables 
    // display menu 
    // get and process users choice 
    // showbalance()
    // deposit()
    // withdraw()
    // exit message 
import java.util.Scanner;
/**
 * Bankingprogram
 */
public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();
    private int nextaccountnumber = 100001;
    static Scanner input = new Scanner(System.in);
    public int CreateAccount(){
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter the PIN: ");
        int pin = input.nextInt();
        if (pin < 1000 || pin >9999) {
            System.out.println("Invalid pin");
            return 0;
        }   
        Account account = new Account(nextaccountnumber,name,pin,0);
        accounts.add(account);
        // System.out.println(accounts.size());
        System.out.println("------x------x------x");
        System.out.println("Account created Succesfully!");
        System.out.println("Accounnt Number: "+nextaccountnumber);
        nextaccountnumber++;
        System.out.println("Holder Name: "+name);
        System.out.println("Balance: $"+ 0);
        return pin;
    }
    public void Login(){
        System.out.print("Enter your Account Number: ");
        int enteredaccountnumber = input.nextInt();
        System.out.print("Enter your Pin: ");
        int pin = input.nextInt();
        boolean found = false;
        for(int i = 0 ; i < accounts.size() ; i++){
            Account account = accounts.get(i);
            if (account.getAccountNumber() == enteredaccountnumber) {
                found = true;
            if (account.getPin() == pin) {
                System.out.println("Successfully loggedin");
                AccountMenu(account);
                break;
            }
            else{
                System.out.println("Incorrect pin");
                break;
            }
            }
        }
        if (!found) {
            System.out.println("Account not found");
        }
    }
    public void AccountMenu(Account account){
        boolean running = true;
        System.out.println("-------------------");
        System.out.println("WELCOME "+account.getHodlerName());
        System.out.println("-------------------");
        while (running) {
            System.out.println("-------------------");
            System.out.println("ACCOUNT MENU ");
            System.out.println("-------------------");

            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Change Pin");
            System.out.println("5. Logout");
            System.out.print("Enter your choice:");
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    ShowBalance(account);
                    break;
                case 2:
                    deposit(account);
                    break;
                case 3:
                    withdraw(account);
                    break;
                case 4:
                    changepin(account);
                    break;
                case 5:
                    running = false;
                    System.out.println("Loggedout successfully");
                    break;
            
                default:
                    break;
            }
        }
    }
    public double deposit(Account account){
        System.out.print("Enter the amount to deposit: ");
        double depositamount = input.nextDouble();
        if (depositamount < 0) {
            System.out.println("Amount can not be -ve");
            return 0;
        }
        else{
            double newbalance = account.getBalance() + depositamount;
            account.setBalance(newbalance);
            return depositamount;
        }
    }
    public double withdraw(Account account){
        System.out.print("Enter the amount to withdraw: ");
        double withdrawamount = input.nextDouble();
        if (withdrawamount < 0 ) {
            System.out.println("Amount can not be -ve");
            return 0;
        }
        else if (withdrawamount > account.getBalance()) {
            System.out.println("You can not withdraw the ammount greater than the balance");
            return 0;
        }
        else{
            double newbalance = account.getBalance() - withdrawamount;
            account.setBalance(newbalance);
            return withdrawamount;
        }
    }
    public void ShowBalance(Account account){
        System.out.println("Current balance: $"+account.getBalance());
    }
    public void changepin(Account account){
        System.out.print("Enter the current pin: ");
        int  pin = input.nextInt();
        if (pin != account.getPin()) {
            System.out.println("Incorrect pin");
            return;
        }
        System.out.print("Enter the new pin: ");
        int newpin = input.nextInt();
        if (newpin < 1000 || newpin > 9999 ) {
            System.out.println("Invalid pin");
            return;
        }
        account.setPin(newpin);
        System.out.println("pin changed successfully");
    }
}