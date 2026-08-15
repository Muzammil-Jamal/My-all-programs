import java.util.Scanner;
public class Functions_3 {
    public static void main(String[] args) {
        String name = "Vecna";
        int age = 18;
        String lastname = "AKA muzammil";
        happyBirthday(name , age);
        Square(age);
        System.out.println(Fullname(name, lastname));
        System.out.println(userage());
        
    }
    static void happyBirthday(String name, int age){
        System.out.println("happy birthday to you" );
        System.out.printf("happy birthday dear %s \n", name);
        System.out.printf("u r %d years old \n" , age);
        System.out.println("happy birthday to you");
    }
    static void Square(int number){
        System.out.println(Math.pow(number, 3));
        System.out.println(  number * number);
    }
    static String Fullname(String firstname, String lastname){
        return firstname + " " + lastname;
    }
    static String userage(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int x = sc.nextInt();
        if(x>=18){
            return "you can access";
        }
        else{
            return "you cant access";
        }
    }
}
