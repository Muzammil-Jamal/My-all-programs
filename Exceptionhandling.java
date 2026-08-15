import java.util.InputMismatchException;
import java.util.Scanner;

public class Exceptionhandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
             System.out.print("Enter the number:");
            int n = sc.nextInt();
            System.out.println(n);
            } 
            catch (ArithmeticException e) {
            System.out.println("numbers cant be divided by zero");
            }
            catch(InputMismatchException e){
                System.out.println("This should be a number");
            }
            catch(Exception e){
                System.out.println("Something went wrong");
            }
            finally{
                System.out.println("program end, bye");
            }
    }
}