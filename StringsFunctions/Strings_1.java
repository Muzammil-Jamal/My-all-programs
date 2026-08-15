package StringsFunctions;
//       1 thing to remmber: Strings are immutable , means u can not change it once you declared, u have to make new string
public class Strings_1 {
    public static void main(String[] args) {
        //      Concatenation 
        String firstname = "Muzammil";
        String lastname = "Jamal";
        String fullname = firstname +" "+ lastname;
        System.out.println(fullname);
        //      Length 
        System.out.println(fullname.length());
        //      CharAt
        for(int i=0;i<fullname.length();i++){
            System.out.println(fullname.charAt(i));
        }
        //      Comparision 
        // this functions check these conditions
        // String 1 > String 2  --> +ve value
        // String 1 = String 2  it will give 0
        // String 1 < String 2  --> -ve value
        if (firstname.compareTo(fullname) == 0) {
            System.out.println("Strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }
        //      Substring
        String sentence = "my name is muzammil";
        String name = sentence.substring(0,7);
        String name1 = sentence.substring(0,sentence.length());
        System.out.println(name);
        System.out.println(name1);
        if (n==1){
            System.err.println("monday");
        }
        else if(n==2){
            System.out.println("Tuesday");
        }
        else if(n==3){
            System.out.println("Wednesday");
        }
        else if(n==4){
            System.out.println("Thursday");
        }
        else if(n==5){
            System.out.println("Friday");
        }
        else if(n==6){
            System.out.println("Saturday");
        }
        else if(n==7){
        System.out.println("Sunday");
        }
        else{
            System.out.println("Invalid number");
        }
    }
}
