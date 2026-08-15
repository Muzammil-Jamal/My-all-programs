package Sorting;
import java.util.Scanner;
public class Insertionsortingoptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of the array:");
        int Size = sc.nextInt();
        int arr[] = new int[Size];
        for(int i = 0 ; i < Size ; i++){
            System.out.print("Enter the number for the array to sort:");
            arr[i] = sc.nextInt();
        }
        for(int i = 1 ; i < arr.length ; i++){
            int current = arr[i];
            int j = i-1;
            while (j >= 0 && current < arr[j]) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = current;
        }
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
