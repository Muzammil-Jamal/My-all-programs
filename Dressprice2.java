import java.util.*;

class Dressprice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the discounted selling price (DSP): ");
        double DSP = sc.nextDouble();

        System.out.print("Enter the discount percentage (DP): ");
        double DP = sc.nextDouble();

        if (DP > 100) {
            System.out.println("That much sale is not available");
            return;
        }

        double CSP = DSP / (1 - (DP / 100));

        System.out.println("Here is your original selling price: " + CSP);
    }
}
