import java.util.*;
public class twoinputs_by_3rd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number(n1):");
        int n1 = sc.nextInt();
        System.out.print("Enter the second number(n2):");
        int n2 = sc.nextInt();
         while (n1>n2) {
                System.out.print("Enter the first number again:");
                n1 = sc.nextInt();
            }
        System.out.print("Enter the third number which will be used as a divisor:");
        int n3 = sc.nextInt();
        for(int i=n1; i<=n2; i++){
            if(i%n3==0){
               System.out.println(i);
            }
        }
        // int i=n1;
        // while (i<=n2) {
        //     i++;
        //     if (i%n3==0) {
        //         System.out.println(i);
        //     }
        // }
    }
}
    
