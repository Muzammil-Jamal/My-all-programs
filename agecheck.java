import java.util.*;
class agecheck{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age:");
        int age = sc.nextInt(); 
        if (age >= 18) {
            System.out.println("You are an adult.");
        }
        else{
            System.out.println("You are not an adult, sorry you are not allowed to enter in this website");
        }
    }
}
