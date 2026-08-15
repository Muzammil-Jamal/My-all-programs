import java.util.*;
public class patterns {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the n(no. of rows):");
        int n = sc.nextInt();
        System.out.print("Enter the m(no. of columns):");
        int m = sc.nextInt();
       // rows wala kaam outer loop kar rahe hen
       for(int i=1; i<=n;i++){
          //  columns wala kaam inner loop kar rahe hen
           for(int j=1;  j<=m ;j++){
             //   cell --> (i,j)
               if (i == 1 || j == 1 || i == n || j ==  m) {
                System.out.print("*");   
                }else{
                   System.out.print(" ");
                }
            }
            System.out.println();
        } 
    }
}
