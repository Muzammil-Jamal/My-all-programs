// Take an array of Strings input from the user and find the cumulative (combined) length of all those strings.
package StringsFunctions;
import java.util.*;
public class Strings_2 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter number of Strings:");
        int n = inp.nextInt();
        inp.nextLine();
        String[] S = new String[n];
        int L=0;
        for(int i=0;i<n;i++){
            System.out.print("Enter your name:");
            S[i] = inp.nextLine();
            L=L+S[i].length();
        }
        System.out.print(" The combined length of all string is:");
        System.out.println(L);
    }
}
