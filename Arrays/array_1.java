  // took input elements of array, and print them all 
package Arrays;
import java.util.*;
public class array_1  {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        // int[] Marks = new int[3];
        // int i=0;
        // while (i<3) {
        // System.out.print("Enter number = "); 
        // Marks[i]=inp.nextInt();
        // i++;    
        // }
        // int n = 0;
        // while (n<3) {
        //     System.out.println(Marks[n]);
        //     n++;
        // }
        //  Take an array of names as input from the user and print them on the screen.  apna college home work
        System.out.print("Enter the size:");
        int Size = inp.nextInt();
        String[] names = new String[Size];
        for(int i = 0; i<Size; i++){
            System.out.print("Enter your name please:");
            names[i] = inp.next();
        }
        for(int i = 0; i<Size;i++){
            System.out.println(names[i]);
        }
    }
}
