import java.util.Scanner;
public class checknum_Func {
    public static void checkNum(int n){
        if (n%2==0) {
            System.out.println("It is an even number.");
        }else{
            System.out.println("It is an odd number");
        }
        return;
    }
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n = inp.nextInt();
        checkNum(n);
        
    }
}
