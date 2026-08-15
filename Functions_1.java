import java.util.*;
class Functions_1 {
    // public static void printMyName(String name){
    //     System.out.println(name);
    //     return;     
    // }
    public static int printSum(int a, int b){
        int Sum = a+b;
        return Sum;
    }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Enter your name = ");
    //     String name = sc.next();
    //     printMyName(name);
    // }
                    // for Sum:
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number(a):");
        int a = sc.nextInt();
        System.out.print("Enter the number(b):");
        int b = sc.nextInt();
        int result = printSum(a, b);
        System.out.println("Your sum is:" + result);
    }

                        // for product:
//         public static int printProd(int a, int b){
//             int prod = a*b;
//             return prod;
//         }
//         public static void main(String[] args) {
//             Scanner sc = new Scanner(System.in);
//             System.out.print("Enter the number(a): ");
//             int a = sc.nextInt();
//             System.out.print("Enter the number(a): ");
//             int b = sc.nextInt();
//             int result = printProd(a, b);
//             System.out.println("Your product is: "+ result);
//     }
}
