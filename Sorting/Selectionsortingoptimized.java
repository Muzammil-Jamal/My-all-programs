package Sorting;
import java.util.Scanner;
public class Selectionsortingoptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of the array:");
        int Size = sc.nextInt();
        int arr[] = new int[Size];
        for(int i = 0; i < Size ; i++){
            System.out.print("Enter the number for an array to sort:");
            arr[i] = sc.nextInt();
        }
        for(int i = 0 ; i < arr.length-1 ; i++){
            int smallest = i;
            for(int j = i+1 ; j < arr.length ; j++){
                if (arr[smallest] > arr[j]) {
                    smallest = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
        }
        for(int i = 0; i < arr.length ; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
