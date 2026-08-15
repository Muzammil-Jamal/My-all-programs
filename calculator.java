import java.util.*;
class calcualtor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number(a):");
        float a = sc.nextInt();
        System.out.print("Enter the second number(b):");
        float b = sc.nextInt();
        System.out.print("Enter the operator:");
        int operator = sc.next().charAt(0);
        switch (operator) {
            case '+':
                float sum = a+b;
                System.out.println(sum);
                break;
            case '-':
                float diff = a-b;
                System.out.println(diff);
                break;
            case '*':
                float mult = a*b;
                System.out.println(mult);
                break;
            case '/':
                float div = a/b;
                System.out.println(div);
                break;
            case '%':
                float rem = a%b;
                System.out.println(rem);
            default:
                System.out.println("Invalid Operator");
                
        }
            System.out.printf("Age: %d", 20); // formatted output

    }
}