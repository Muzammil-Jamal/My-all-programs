import java.util.*;
public class keep_taking_input_2 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number eiter 1 or 0:");
        int n = sc.nextInt();
        while (n<0 || n>1) {
            System.out.print("Enter the number again:");
            n = sc.nextInt();
        }
        if (n==0) {
            System.out.print("The program is stopped now,Thanks.");
            return;
        }
         int marks;
        while (n==1) {
            System.out.print("Enter the marks:");
            marks = sc.nextInt();
            if(marks>100){
                System.out.println("The number should not be greater than 100.");
                System.out.println("Thanks.");
                return;
            }
            else if (marks==0) {
                System.out.println("The program is stopped now,Thanks.");
                return;
            }
            else if (marks >= 90) {
                System.out.println("This is good.");
            }
            else if (marks>=60 && marks<=89) {
                System.out.println("This is also good.");
            }
            else if (marks>=0 && marks<=59) {
                System.out.println("This is good as well.");
            }
            else{
                 System.out.println("marks should not be in negative sir.");
            }
            System.out.print("Enter the number eiter 1 or 0:");
            n = sc.nextInt();
             while (n<0 || n>1) {
            System.out.print("Enter the number again:");
            n = sc.nextInt();
        }
        }
        if (n==0) {
            System.out.print("The program is stopped now,Thanks.");
            return;
        }   
    }
}
