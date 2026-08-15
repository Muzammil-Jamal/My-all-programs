import java.util.*;
class Switchcase{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the button:");
        int button = sc.nextInt();
        switch (button) {
            case 1:
                System.out.println("Hello");
                break;
            case 2:
                System.out.println("Assalam o alaikum");
                break;
            case 3:
                System.out.println("Walaikum assalam");
                break;
            default:
                System.out.println("Invalid button");
        }
    }
}