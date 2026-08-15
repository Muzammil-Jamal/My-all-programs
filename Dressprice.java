import java.util.*;

class Dressprice{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    //     System.out.print("Enter the Current selling price(CSP):");
    //     int CSP = sc.nextInt();
    //     System.out.print("Enter the Discounted Percentage(DP):");
    //     int DP = sc.nextInt();
    //     if (DP > 100) {
    //         System.out.println("That much discount is not available");
    //         return ;
    //     }        
    //     int dressprice = CSP*DP/100;
    //     System.out.print("Here is the Discounted selling price(DSP):");
    //     int DSP = CSP - dressprice;  

    //    System.out.println(DSP);
    System.out.print("Enter username:");
        String username = sc.nextLine();
        System.out.print("Enter email:");
        String mail = sc.nextLine();
        if(!mail.contains("@") || !mail.endsWith(".com")){
            System.out.println("mail is not correct");
        }
    }
}