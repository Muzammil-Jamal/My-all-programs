import java.util.*;
public class Tables {
    public static void main(String[]args){
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the number for table(n):");
        int n = sc.nextInt();
        //By simple method
        // System.out.println(n*1);
        // System.out.println(n*2);
        // System.out.println(n*3);
        // System.out.println(n*4);
        // System.out.println(n*5);
        // System.out.println(n*6);
        // System.out.println(n*7);
        // System.out.println(n*8);
        // System.out.println(n*9);
        // System.out.println(n*10);
        // By for loop
        for(int i = 1; i <= 10;i++ ){
           System.out.println(n*i);
        }
    }
}
