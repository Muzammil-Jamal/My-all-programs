import java.util.Scanner;
public class halfpyramid_pattern {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in); 
        // System.out.println("*");
        // System.out.println("**");
        // System.out.println("***");
        // System.out.println("****");
        //          "half pyramid"
        // int n=4;                     "where n means total number of rows"
        // for(int i = 1; i<=n;i++){
        //     for(int j =1;j<=i;j++ ){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        //          "half inverted pyramid"
        // int n =4;
        // for(int i = n; i >= 1 ;i--){
        //     for(int j = 1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        //          "inverted half pyramid" 
        //outer loop
        // int n = 4;
        // for(int i = 1; i<=n ; i++){
        //     //inner loop --> space print
        //     for(int j=1;j<=n-i;j++){
        //         System.out.print(" ");
        //     }
        //     // inner loop --> star print
        //     for(int j=1 ; j<=i ; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        //      "half pyramid with numbers"
        // System.out.print("Enter the number(n):");
        // int n = inp.nextInt();
        // for(int i = 1 ; i<=n; i++){
        //     for(int j=1; j<=i;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }
        //      "inverted half pyramid with numbers"
        //  System.out.print("Ente the number(n):");
        // int n = inp.nextInt();
        // for(int i = 1 ; i<=n ; i++){
        //     for(int j=1; j<=n-i+1;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }
        //         "half pyramid with increasing numbers" or "Floyds triangle"
        // System.out.print("Enter the number(n):");
        // int n = inp.nextInt();
        // int numbers = 1;
        // for(int i = 1; i <= n ; i++){
        //     for(int j = 1 ; j <= i ; j++){
        //         System.out.print(numbers + " ");
        //         numbers++;
        //     }
        //     System.out.println();
        // }
        //          "0-1 Triangle"
        System.out.print("Enter the number:");
        int n = inp.nextInt();
        int sum;
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1; j <= i ; j++){
                sum = i+j;
                if (sum%2==0) {
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
}
