package Arrays;
import java.util.Scanner;
public class arrays_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int Size = sc.nextInt();
        int A[] = new int [Size];
        for(int i = 0 ; i < Size ; i++){
            System.out.print("Enter the number in the array:");
            A[i] = sc.nextInt();
        }
        // int A[] = {1,2,2,2,2,3,4};
        System.out.print("Enter the number you want to find that how many times it appears:");
        int target = sc.nextInt();
        int count = 0;
        for(int i = 0 ; i < Size ; i++ ){
            if (target == A[i]) {
                count++;
            }
        }
        System.out.println("The number whose occurence in the array is:" +" "+count);
    }
}
