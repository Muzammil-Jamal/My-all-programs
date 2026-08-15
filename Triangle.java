import java.util.*;
public class Triangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length(a):");
        double a = sc.nextInt();
        System.out.print("Enter the length(b):");
        double b = sc.nextInt();
        System.out.print("Enter the length(c):");
        double c = sc.nextInt();
        System.out.print("The semi parameter(S)is:");
        double S = (a+b+c)/2;
        System.out.println(S);
        System.out.print("Area of Triangle(A):");
        double A = Math.sqrt(S*(S-a)*(S-b)*(S-c));
        System.out.print(A);
    }
}
