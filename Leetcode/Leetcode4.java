package Leetcode;
/*
    -----------------------------
    Question of Reversing String
    -----------------------------
*/
public class Leetcode4 {
    public static void main(String[] args) {
        // https://leetcode.com/problems/reverse-string/description/
        char s[] = {'h','e','l','l','o'};
        for(int i = s.length-1; i >= 0 ; i--){
            System.out.print(s[i]);
        }
    }
}
