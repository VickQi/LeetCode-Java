package tech.qihaizhi.leetcode.array.duplicate;

public class Solution {
    public int findRepeatNumber(int[] nums) {
        int[] pos = new int[nums.length];
        for( int num:nums ) {
            if(pos[num]>0){
                return num;
            }
            pos[num]++;
        }
        return -1;
    }
}
