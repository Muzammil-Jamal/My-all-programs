// take a matrix as input form the user, search for a given number x and print the indices at which it occurs
package Arrays;
import java.util.Scanner;
public class array_5 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
         System.out.print("Enter rows of matrix:");
        int m = inp.nextInt();
        System.out.print("Enter columns of matrix:");
        int n = inp.nextInt();

        int [][] numbers = new int[m][n];
        for(int i = 0; i<m; i++){
            for(int j = 0; j<n; j++ ){
                System.out.print("Enter the numbers of matrix:");
                numbers[i][j] = inp.nextInt();
            }
        }
        System.out.print("Enter the value of x:");
        int x = inp.nextInt();
        for(int i = 0; i<m; i++){
            for(int j = 0; j<n; j++ ){
               if(x==numbers[i][j]){
                System.out.print("x fount at location ("+i+","+j+")");
                return;
               }
            }
            System.out.println();
        }
        System.out.println("x does not exist");
    }
}
