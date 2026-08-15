//  multiply 2 matrices 
package Arrays;
import java.util.*;
public class array_4SirBS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows for matrix A:");
        int R = sc.nextInt();
        System.out.print("Enter the columns for matrix A:");
        int C = sc.nextInt();
        System.out.print("Enter the rows for matrix B:");
        int r = sc.nextInt();
        System.out.print("Enter the columns for matrix B:");
        int c = sc.nextInt(); 
        int [][] A = new int[R][C];
        int [][] B = new int[r][c];
        if (C!=r) {
            System.out.println("Invalid dimension");
            return;
        }
        for(int i = 0; i<R ; i++){
            for(int j = 0; j<C ; j++){
                System.out.print("Enter the values of Matrix A:");
                A[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i<r;i++){
            for(int j = 0;j<c;j++){
                System.out.print("Enter the values of Matrix B:");
                B[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrix A:");
        for(int i = 0; i<R;i++){
            for(int j = 0; j<C;j++){
                System.out.print(A[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Matrix B:");
        for(int i = 0; i<r;i++){
            for(int j = 0; j<c;j++){
                System.out.print(B[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("The answer of the matrix(AxB) is:");
        // for d[0][0]:
        int x = 0;
        for(int k = 0; k<3; k++){
            x = x + A[0][k]*B[k][0];
        }
         System.out.print(x+ " ");
        // for d[0][1]:
        x = 0;
        for(int k = 0;k<3;k++){
            x = x + A[0][k]*B[k][1];
        }
        System.out.println(x + " ");
        // d[1][0];
        x = 0;
        for(int k = 0; k<3 ; k++){
            x = x + A[1][k]*B[k][0];
        }
        System.out.print(x+" ");
        // d[1][1]:
        x = 0;
        for(int k = 0 ; k<3 ; k++){
            x = x + A[1][k]*B[k][1];
        }
        System.out.print(x);
    }
}
