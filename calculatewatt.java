import java.util.*;
public class calculatewatt {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the current (in amperes):");
        int current = sc.nextInt();
        System.out.print("Enter Voltage(in volts):");
        int volts = sc.nextInt();
        System.out.print("The Power consumption(in watts)is:");
        int watts = current*volts;
        System.out.print(watts + " watts");
        
    }
}
