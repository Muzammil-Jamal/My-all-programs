//import java.util.Scanner;
public class Strings {
    public static void main(String[] args) {
       // Scanner inp = new Scanner(System.in);
        String s1;
        String nu = "0123456789012345678901234567890123456789";
        String s2 = "Hello students! my name is xyz";
       // s1 = inp.nextLine();
        //String s3 = s1 +" "+ s2;
         int n1=343;
        //System.out.println(s3+" "+n1);
        System.out.println(s2.toUpperCase());
        System.out.println(s2.toLowerCase());
        System.out.println(s2.indexOf("my"));
        System.out.println(s2.toUpperCase().indexOf("H"));
        String a = "Programming  Fundamentals\n Week:\t\t5\n TOPIC:\t\tStrings";
        String chota = "Java Programming";
        System.out.println(a);
        System.out.println("comparing ="+a.compareTo("Probhai"));
        System.out.println(a.charAt(0) );
        System.out.println(a.codePointAt(5) );
         System.out.println(a.compareTo("program") );
        System.out.println(a.compareToIgnoreCase(chota) );
       
        //System.out.println(a.concat(chota) );
        System.out.println("CONTAINS="+a.contains("Program") );
       
        //System.out.println(chota.endsWith("Programming") );
        //System.out.println(chota.equals("Java Programming") );
        //System.out.println(chota.equalsIgnoreCase("Java Programming"));
        //System.out.println(a.getBytes());
        // System.out.println(a.indexOf(a, beginIndex, endIndex));
        // System.out.println(a.lastIndexOf(a, fromIndex));
       // System.out.println(chota.length());
       // System.out.println(a.replace("fundamentals", "java"));
        // System.out.println(a.split(<String>) );
        // System.out.println(a.strip());
        // System.out.println(a.substring(beginIndex, endIndex));
        // System.out.println(a.trim());
        String s4 = "123";
         //System.out.println(a.valueOf(chota));
         
    }
}
