package tech.qihaizhi.leetcode.array.missingnumber;

public class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length + 1;
        int shouldSum = n*(n-1)/2;
        int actualSum = 0;
        for(int num:nums){
            actualSum += num;
        }
        return shouldSum - actualSum;
    }
}
