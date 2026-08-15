package Leetcode;
/*
    ----------------------------
    Question of 1D array 
    ----------------------------
 */
public class Leetcode1 {
   public static void main(String[] args) {
    //  https://leetcode.com/problems/running-sum-of-1d-array/description/
    int arr[] = {1,2,3,4};
    int total = 0;
        for(int i = 0 ; i < arr.length; i++){
            total = total + arr[i];
            System.out.println(total);
        }
   }
}
//        class Solution {
//         public int[] runningSum(int[] nums) {
//     int[] result = new int[nums.length];
//     int total = 0;
    
//     for (int i = 0; i < nums.length; i++) {
//         total = total + nums[i];
//         result[i] = total;
//     }
    
//     return result;
// }
// }

