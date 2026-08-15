package Leetcode;
/*
    -----------------------------------
    Question of Move zeroes(2 pointers)
    ----------------------- -----------
 */
import java.util.Arrays;
public class Leetcode2 {
    public static void main(String[] args) {
        // https://leetcode.com/problems/move-zeroes/
        int nums[] = {0,0,1}; // fails at [0,0,1]
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] == 0){
                for(int j = i ; j < nums.length-1 ; j++){
                    nums[j] = nums[j+1];

                }
                nums[nums.length-1] = 0;
            }
        }
        System.out.println(Arrays.toString(nums));
    }
}
