   // took input size of array and its elements and took input x and find its index(its also called linear search in which we go thorugh values 1 by 1 straight forward)
package Arrays;
import java.util.Scanner;
public class array_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int Size = sc.nextInt();
        int numbers[] = new int[Size];
        for(int i = 0; i<Size;i++){
            System.out.print("Enter the value of elements of numbers array:");
            numbers[i] = sc.nextInt();
        }
        System.out.print("Enter the value of x:");
        int x = sc.nextInt();
        for(int i = 0; i<Size;i++){
           System.out.println(numbers[i]);
           if (x == numbers[i]) {
                System.out.println("x fount at index: "+i);            
                return;
            }
        }
        System.out.println("x does not exist");
    }
}
