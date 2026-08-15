package StringsFunctions;
import java.util.Scanner;
public class Strings_3 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the e-mail:");
        String mail = inp.nextLine();
        if (mail.contains("@gmail.com") ) {
           System.out.println(mail);
        }else{
            System.out.println("Invalid mail");
        }
        
    }
}