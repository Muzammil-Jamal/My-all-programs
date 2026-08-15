import java.util.Scanner;
public class Tables_Func {
    public static void printTable(int n){
        for(int i = 1; i<=10;i++){
            System.out.println(n*i);
        }
        return;
    }
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n = inp.nextInt();
        printTable(n);
    }
}
