import java.util.*;
public class desceding_nums {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n = sc.nextInt();
        while(n<0){
            System.out.print("Enter the number again:");
            n = sc.nextInt();
        }
        for(int i = n; i >= 0;i=i-1){
            System.out.println(i);
        }
    }
}
