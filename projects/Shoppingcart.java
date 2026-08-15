package projects;
import java.util.Scanner;
public class Shoppingcart {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("What would you like to buy: ");
        String buy = input.next();
        System.out.print("What is the price for each: ");
        double price = input.nextDouble();
        System.out.print("How many would you like to buy: ");
        int items = input.nextInt();
        System.out.println("You have bought "+ items +" "+  buy);
        double total = price * items;
        char currency = '$' ;
        System.out.println("Your total is "+currency + total );
    }
}
