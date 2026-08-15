import java.util.*;
public class greatorless {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number(a):");
        int a = sc.nextInt();
        System.out.print("Enter the second number(b):");
        int b = sc.nextInt();
        if (a == b) {
            System.out.println("Both numbers are equal");
        }
        else if(a > b){
            System.out.println("a is greater than b");
        }
        else{
            System.out.println("b is greater than a");
        }
    }
}
    
