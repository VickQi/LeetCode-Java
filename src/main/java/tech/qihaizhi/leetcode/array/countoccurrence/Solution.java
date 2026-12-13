package tech.qihaizhi.leetcode.array.countoccurrence;

public class Solution {
    public int search(int[] nums, int target) {
        int occurTimes = 0;
        for(int num:nums){
            if(num==target){
                occurTimes++;
            }
            if(occurTimes>0 && num!=target){
                break;
            }
        }
        return occurTimes;
    }
}
