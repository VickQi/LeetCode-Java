package tech.qihaizhi.leetcode.array.shuffle;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Main {
    public static void main(String[] args) {

        log.info("开始测试！");

        int [] input = {2,5,1,3,4,7};
        int n = 3;

        int[] output = Solution.shuffle(input, n);

        log.info("input={}, output={}", input, output);

    }


    /**
     * 击败 6.72%
     * */
    static class Solution {
        public static int[] shuffle(int[] nums, int n) {
            int[] output = new int[nums.length];
            int[] n1 = new int[n];
            int[] n2 = new int[n];
            for(int i=0;i<n;i++){
                n1[i] = nums[i];
            }
            for(int i=0;i<n;i++){
                n2[i] = nums[i+n];
            }
            int j = 0;
            int k = 0;
            for(int i=0;i<nums.length;i++){
                if(i%2==0){
                    output[i] = n1[j++];
                }else{
                    output[i] = n2[k++];
                }
            }
            return output;
        }
    }
}