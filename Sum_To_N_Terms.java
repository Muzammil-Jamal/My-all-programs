// By normal Method:
// import java.util.*;
// public class sum {
//     public static void main(String[]args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the first number(a):");
//         int a = sc.nextInt();
//         System.out.print("Enter total no.of terms(n):");
//         int n = sc.nextInt();
//         System.out.print("Enter the difference between the numbers(d):");
//         int d = sc.nextInt();
//         System.out.print("The Sum to n terms is: ");
//         int Sum = n/2*(2*a+(n-1)*d);
//         System.out.print(Sum);
//     }
// }
// By for loop:
import java.util.*;
class Sum_To_N_Terms{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first natural numbers(n):");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 0;i <= n; i++ ){
            sum = sum + i;
        }
        System.out.print("The Sum to n natural numbers are: ");
        System.out.print(sum);
    }
}
