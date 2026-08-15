import java.util.Scanner;
class array_9SirBS{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows for the matrix(R):");
        int R = sc.nextInt();
        System.out.print("Enter the column for the matrix(C):");
        int C = sc.nextInt();
        int [][] A = new int[R][C];
        for(int i = 0; i < R ; i++){
            for(int j = 0; j < C; j++){
            System.out.print("Enter the elements of matrix(A):");
             A[i][j] = sc.nextInt();   
            }
        }
        System.out.println("matrix A = ");
        for(int i = 0; i < R; i++){
            for(int j =0; j < C; j++){
                System.out.printf("%3d",A[i][j]);
            }
            System.out.println();
        }
    }
}