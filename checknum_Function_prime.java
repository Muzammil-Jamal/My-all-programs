import java.util.Scanner;
public class checknum_Function_prime {
    public static void printPrimeNum(int n){
        for(int i = 2; i<n;i++){
            if (n%i==0) {
                System.out.println("It is a Composite number.");
                return;
            }
        }
        System.out.println("It is a Prime number.");
        return ;
    }
    public static void main(String[]args){
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n = inp.nextInt();
        printPrimeNum(n);
    }
}
