import java.util.*;

class Percentage{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your obtained marks:");
       float a = sc.nextInt();
       System.out.print("Enter the total marks:");
       float b = sc.nextInt();
       System.out.print("Your percentage is:");
       float Percentage = (a / b)*100;
        
        System.out.println(Percentage); 
    }
}