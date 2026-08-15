package Arrays;
import java.util.Scanner;
public class arrays_10 {
    public static void main(String[] args) {
        // String[] Fruits = {"mango", "dada","tata"};
        // Fruits[0] = "mama";
        // for(int i = 0 ; i < Fruits.length ; i++){
        //     System.out.println(Fruits[i]);
        // }
        // System.out.println(Fruits.length);
        Scanner sc = new Scanner(System.in);
        System.out.print("What number of Food do u want:");
        int Size = sc.nextInt();
        sc.nextLine();
        String[] Foods = new String[Size];
        for(int i = 0 ; i < Size ; i++){
            System.out.print("Enter the Food:");
            Foods[i] = sc.nextLine();
        }
        for(String Food : Foods){
            System.out.println(Food);
        }


        // strings ko me == se compare nahi kar sakt ais ke liye mujhe string function hi use karna hoga which .equals
        System.out.print("Enter the target to find:");
        String target = sc.nextLine();
        for(int i = 0; i < Foods.length ; i++){
            if (Foods[i].equals(target)) {
                System.out.println("We found the target at index: " + i);
                return ;
            }   
        }
         System.out.print("Target does not exist in the array");
}
}
