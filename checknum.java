import java.util.*;
public class checknum {
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number(n):");
        int n = sc.nextInt();
        // if (n%2 == 0) {
        //     System.out.println("It is an Even number.");
        // }
        // else{
        //     System.out.println("It is an odd number");
        // }
        while (true) {
             if (n>=0){
            System.out.print("Enter the number again:");
            n = sc.nextInt();
            }
            else{
                return;
            }   
        }
    }
    
}
