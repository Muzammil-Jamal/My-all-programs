package Sorting;
import java.util.Scanner;
public class Bubblesortingoptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int Size = sc.nextInt();
        int arr[] = new int[Size];
        for(int i = 0 ; i < Size ; i++){
            System.out.print("Enter the number for the array to sort:");
            arr[i] = sc.nextInt();
        }
        for(int i = 0 ; i < arr.length-1 ; i++){
            for(int j = 0 ; j < arr.length-1-i; j++){
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for(int i = 0 ; i< arr.length ; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
