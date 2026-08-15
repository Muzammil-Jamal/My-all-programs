import java.util.*;
public class Functions_2 {
    public static int factorial(){
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number(n):");
        int n = sc.nextInt();
        int facto = 1;
        for(int i = 1;i<=n;i++){
            facto = facto*i;
        }
        System.out.print("The factorial of n is:");
        return facto;
    }
    public static void main(String[]args){
            // Scanner sc = new Scanner(System.in);
            // System.out.print("Enter the number(n):");
            // int n = sc.nextInt();
            // System.out.print("The factorial of n is:");
            System.out.println(factorial());
    }
}

