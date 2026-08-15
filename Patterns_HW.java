import java.util.Scanner;
public class Patterns_HW {
    public static void main(String[]args){
        Scanner inp = new Scanner(System.in);
        //          "Print a Solid Rhombus "
        System.out.print("Enter the total number of rows:");
        int n = inp.nextInt();
             System.out.print("Enter the total number of columns:");
        int m = inp.nextInt();
        // for(int i=n; i>=1; i--) {
        //    for(int j=1; j<i; j++) {
        //        System.out.print(" ");
        //    }
        // for(int i = 1 ; i <= n ; i++ ){
        //     for(int j = 1 ; j <= m ; j++ ){
        //         System.out.print("*"+" ");
        //     }
        //     System.out.println();
        // }
        //          "Print a number pyramid"
        int numbers = 1;
        for(int i = n ; i <= n ; i++ ){
            for(int j = 1 ; j <= i ; j++ ){
                System.out.print(numbers);
                numbers++;
            }
            System.out.println();
       }
    }
}
