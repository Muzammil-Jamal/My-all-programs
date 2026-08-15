//  took input array elements and put them in the expression to find the value of y
package Arrays;
import java.util.Scanner;
public class array_2 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        float[] x = new float[6];
        int i = 0;
        while (i<6) {
            System.out.print("Enter:");
            x[i] = inp.nextFloat();
            i++;
        }
        i = 0;
        float y ;
        while (i<6) {
            y=2*x[i]*x[i]-5*x[i]+10;
            System.out.println(y);
            i++;
        }
    }
}
