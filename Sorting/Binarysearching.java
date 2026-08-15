package Sorting;

public class Binarysearching {
    public static void main(String[] args) {
    int[] arr = {5, 10, 18, 25, 40, 60, 75 , 80};
int key = 40;

int low = 0;
int high = arr.length - 1;

while (low <= high) {
    int mid = (low + high) / 2;

    if (arr[mid] == key) {
        System.out.println("Found at index " + mid);
        break;
    } else if (key > arr[mid]) {
        low = mid + 1;
    } else {
        high = mid - 1;
    }    
    }
    
}
}
