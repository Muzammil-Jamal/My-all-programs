import java.util.Scanner;
public class Percentage_2 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int marks;
        float ObtainedMarks = 0;
        for(int i=1; i<=6;i++){
            System.out.print("Enter the marks = ");
            marks = inp.nextInt();
            while (true) {
               if(marks<=100){
                    break;
                }
                System.out.println("marks can not be greater than 100");
                System.out.print("Enter the marks again:");
                marks = inp.nextInt();
            
            }
            ObtainedMarks = ObtainedMarks + marks;
        }
        System.out.print("Your Obtained Marks are = ");
        System.out.println(ObtainedMarks);
        int Total = 600;
        float percent = (ObtainedMarks/Total)*100;
        System.out.print("Your percentage is:");
        System.out.println(percent);
        if (percent >= 80) {
            System.out.println("Your grade is A");
        }
       else if (percent >= 70) {
            System.out.println("Your grade is B");
        }
       else if (percent >= 60) {
            System.out.println("Your grade is C");
        }
       else if (percent >= 50) {
            System.out.println("Your grade is D");
        }
       else if (percent >= 33) {
            System.out.println("Your grade is E");
        }
       else if (percent >= 0) {
            System.out.println("Your grade is F");
        }
        else{
            System.out.println("none");
        }
    }
}
