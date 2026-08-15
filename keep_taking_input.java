import java.util.*;
public class keep_taking_input {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Countries Population:");
        int Pop = sc.nextInt();
        while (Pop<0) {
            System.out.print("Enter the Population again:");
            Pop = sc.nextInt();
        }
        float Total = 0;
        float n = 0;
        while (Pop>-1) {
            Total = Total + Pop;
            n = n + 1;
            System.out.print("Enter the Countries Population:");
            Pop = sc.nextInt();
        }
        System.out.print("The average of Countries Population is:");
        float avg = Total/n;
        System.out.println(avg);
    }
}
// import java.util.*;
// public class keep_taking_input{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         float total = 0;
//         float n = 0;
//         while (true) {   // while(1)
//             System.out.print("Enter the Countries Population: ");
//             int pop = sc.nextInt();
//             // stop condition
//             if (pop < 0) {
//                 break;
//             }
//             total = total + pop;
//             n = n + 1;
//         }
//        System.out.print("The average Countries population is:");
//        float avg = total/n;
//        System.out.print(avg);
//     }
// }



