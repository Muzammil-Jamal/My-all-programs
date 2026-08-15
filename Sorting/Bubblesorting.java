package Sorting;
import java.util.Arrays;
public class Bubblesorting {
    // static void printarray(int arr[]){
    //     for(int i = 0 ; i<arr.length; i++){
    //        System.out.print(arr[i]+" "); 
    //     }
    // }
    public static void main(String[] args) {
        int arr[] = {7,8,3,1,2};   
        // bubble sort
        for(int i = 0; i < arr.length-1 ; i++){
            for(int j = 0; j < arr.length-1-i ; j++){
                if(arr[j] > arr[j+1]){
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        // function ke begair bhi print kara ja sakta he
        // printarray(arr);
        System.out.println(Arrays.toString(arr)); // ------- ase print kara sakte hen, kiun ke ham normal tareeke se array print nahi kara sakte garage value dega --------
    }
}
