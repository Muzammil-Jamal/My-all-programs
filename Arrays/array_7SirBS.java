//  multiply 2 matrices but calculation must be done in nested loops
// package Arrays;
import java.util.Scanner;
public class array_7SirBS {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the rows for Matrix A(R):");
        int R = inp.nextInt();
        System.out.print("Enter the columns for Matrix A(C):");
        int C = inp.nextInt();
        System.out.print("Enter the rows for Matrix B(r):");
        int r = inp.nextInt();
        System.out.print("Enter the columns for Matrix B(c):");
        int c = inp.nextInt();
        int [][] A = new int[R][C];
        int [][] B = new int [r][c];
        if (C!=r) {
            System.out.println("Multiplication not possible");
            return;
        }
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                System.out.print("Enter the values for Matrix A:");
                A[i][j] = inp.nextInt(); 
            }
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print("Enter the values for Matrix B:");
                B[i][j] = inp.nextInt(); 
            }
        }
        System.out.println("Matrix A =");
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                System.out.print(A[i][j]+" "); 
            }
            System.out.println();
        }
        System.out.println("Matrix B =");
         for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(B[i][j]+" "); 
            }
            System.out.println();
        }
        System.out.println("Your answer of matrix(AxB) is:");
        for(int row = 0; row<R;row++){
            for(int col=0;col<c;col++){
                int x = 0;
                for(int k=0;k<3;k++){
                    int t;
                    t = A[row][k]*B[k][col];
                    x = x+t;
                }
                System.out.print(x+" ");
            }
            System.out.println();
        }
    }
}