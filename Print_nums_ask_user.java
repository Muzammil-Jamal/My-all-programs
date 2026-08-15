import java.util.*;
class Print_nums_ask_user{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the starting number:");
        int a = sc.nextInt();
         while(a<0) {
            System.out.print("Enter the starting number again:");
            a = sc.nextInt();
        }
        System.out.print("Enter the ending number:");
        int b = sc.nextInt();
        while(b<=a) {
                System.out.print("Enter the ending number again:");
                b = sc.nextInt();
            }
            while (a<b) {
                if (a%2==0) {
                    System.out.println(a);
                }
                a=a+1;
            }
    }
}