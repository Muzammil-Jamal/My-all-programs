import java.util.*;
class checknum_prime{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n = sc.nextInt();
        for(int i = 2;i<n;i++){
            if(n%i==0){
                System.out.print("It is a composite number");
                return;
            }
        }
        System.out.print("It is a prime number ");
        return;
    }
}