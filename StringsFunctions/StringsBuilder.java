package StringsFunctions;
import java.util.*;
public class StringsBuilder {
    public static void main(String args[]) {
        //      Strings
        String S = "Tony";
        System.out.println(S);
        System.out.println(S.charAt(0));
        // is ke liye mujhe String builder ki zaroorat paregi
        // S.setCharAt(0,"P    ");
        // System.out.println(S);   
        //      String Builder
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);
        //     char at index 0
        System.out.println(sb.charAt(1));
        //      set char at index 0
        sb.setCharAt(0, 'h');
        System.out.println(sb);
        //      insert at index 0
        sb.insert(0,'S');
        System.out.println(sb);
        //      delete 
    }
}
