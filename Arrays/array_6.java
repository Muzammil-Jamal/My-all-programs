//  Q) take input of a matrix and print its transpose;
package Arrays;
import java.util.Scanner;
public class array_6 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the rows for a matrix:");
        int r = inp.nextInt();
        System.out.print("Enter the columns for a matrix:");
        int c = inp.nextInt();
        int matrix [][] = new int [r][c];
        for(int i = 0; i<r ; i++){
            for(int j  = 0; j<c ; j++){
                System.out.print("Enter the elements for a matrix = ");
                matrix[i][j] = inp.nextInt();
            }
        }
        System.out.println("Your given matrix is = ");
        for(int i = 0; i<r ; i++){
            for(int j = 0; j<c ; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("The transpose of the matrix is =");
        for(int i = 0; i < c ; i++){
            for(int j = 0; j < r ;j++){
                System.out.print(matrix[j][i]+ " ");
            }
            System.out.println();
        }
    }
}
