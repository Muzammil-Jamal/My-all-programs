import java.util.*;
public class Trapezium {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the hieght(h):");
        int h = sc.nextInt();
        System.out.print("Enter the length of parallel side(a):");   
        int a = sc.nextInt();
        System.out.print("Enter the length of parallel side(b):");
        int b = sc.nextInt();
        System.out.print("The Area of Trapezium is:");
        int A = h*(a+b)/2;
        System.out.print(A);
    }
}
