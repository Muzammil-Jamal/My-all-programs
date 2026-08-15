import java.util.*; 
public class Fastprogram1 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int Pin = 1967;
        System.out.print("Enter the PIN code:");
        int pin = sc.nextInt();
        if (pin < 1000 || pin>9999) {
            System.out.println("PIN must be exactly 4 digits");
            return;
        }
        int amount=0;
        if (pin==Pin) {
            System.out.print("Enter the amount to withdraw:" + " Rs");
            amount = sc.nextInt();
        }
        else{
            System.out.println("You entered the wrong PIN, please try again.");
            return;
        }
         System.out.print("Enter your bank account balance:");
        int balance = sc.nextInt();
        if (balance < amount) {
            System.out.println("Insufficient balance");
            return;
        }
        else{
            System.out.println("Wait for the withdrawl...");
        }
        System.out.print("Your bank account balance before withdrawl:");
        System.out.println(balance);
        System.out.print("Amount withdrawn is:");
        System.out.println(amount);
        int updatedbalance = balance - amount;
        System.out.print("Now,your updated balance is:");
        System.out.println(updatedbalance);
    }
}
