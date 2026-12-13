package tech.qihaizhi.leetcode.array.concatenation;

import lombok.extern.slf4j.Slf4j;


@Slf4j
public class Main {
    public static void main(String[] args) {
        log.info("开始测试");
        int[] input = {1,2,1};
        int[] output = Solution.getConcatenation(input);
        log.info("输入：{}, 输出：{}", input, output);
    }
}

class Solution {
    public static int[] getConcatenation(int[] nums) {
        int[] output = new int[2*nums.length];
        for(int i=0;i<nums.length;i++){
            output[i] = nums[i];
        }
        for(int i=0;i<nums.length;i++){
            output[nums.length+i] = nums[i];
        }
        return output;
    }
}