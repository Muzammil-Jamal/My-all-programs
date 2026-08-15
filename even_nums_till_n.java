import java.util.*;
class even_nums_till_n{
    public static void main(String[]args){
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter the the max number(n):");
         int n = sc.nextInt();
    // by for loop:
         //  for(int i = 0; i <= n; i = i+2 ){
    //        System.out.println(i);
    //  }
    // by while loop:
    int i = 0;
    while(i <= n){
        //i++;
        System.out.println(i);
        i=i+2;
    }
    // by do while loop:
    // int i = 0;
    // do{
    //     System.out.println(i);
    //     i++;
    // }while(i<=n);

     
    }
}