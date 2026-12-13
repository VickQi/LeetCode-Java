package tech.qihaizhi.leetcode.complexity;

import lombok.extern.slf4j.Slf4j;

/**
 * 对现有题解批量做经验复杂度分析。
 *
 * <p>运行 {@code main} 会在控制台输出每题实测得到的复杂度，例如：
 * <pre>
 * runningSum.runningSum 当前复杂度:O(N) [拟合指数 1.00, 规模 1000..1048576, ...]
 * </pre>
 */
@Slf4j
public class ComplexityMain {

    public static void main(String[] args) {
        log.info("开始复杂度分析：在成倍递增的输入规模上计时，拟合增长指数");

        report(runningSum());
        report(pivotIndex());
        report(findDuplicate());
        report(missingNumber());
        report(countOccurrence());
        report(isomorphicString());
        report(isSubsequence());
        report(minStackPush());

        log.info("分析结束，sink={}（用于防止 JIT 消除被测调用）", ComplexityAnalyzer.sinkValue());
    }

    private static void report(ComplexityResult result) {
        log.info(result.summary());
    }

    /**
     * 一次遍历累加，期望 O(N)。
     */
    private static ComplexityResult runningSum() {
        var solution = new tech.qihaizhi.leetcode.array.runningsum.Solution();
        return ComplexityAnalyzer.analyze("runningSum.runningSum",
                Inputs::randomIntArray,
                input -> solution.runningSum(input).length);
    }

    /**
     * 先求总和再单次扫描，期望 O(N)。
     */
    private static ComplexityResult pivotIndex() {
        var solution = new tech.qihaizhi.leetcode.array.pivotindex.Solution();
        return ComplexityAnalyzer.analyze("findPivotIndex.pivotIndex",
                Inputs::randomIntArray,
                input -> solution.pivotIndex(input));
    }

    /**
     * 用计数数组做一次扫描，期望 O(N)。
     * 输入构造为前 N-1 个互不相同、末尾重复，逼出最坏情况的全量扫描。
     */
    private static ComplexityResult findDuplicate() {
        var solution = new tech.qihaizhi.leetcode.array.duplicate.Solution();
        return ComplexityAnalyzer.analyze("findRepeatNum.findRepeatNumber",
                size -> {
                    int[] array = Inputs.sortedIntArray(size);
                    array[size - 1] = size - 2;
                    return array;
                },
                input -> solution.findRepeatNumber(input));
    }

    /**
     * 求和公式 + 单次扫描，期望 O(N)。
     */
    private static ComplexityResult missingNumber() {
        var solution = new tech.qihaizhi.leetcode.array.missingnumber.Solution();
        return ComplexityAnalyzer.analyze("missingNumber.missingNumber",
                Inputs::sortedIntArray,
                input -> solution.missingNumber(input));
    }

    /**
     * 当前实现是线性扫描，实测会得到 O(N)；
     * 该题的最优解是两次二分，理论复杂度 O(logN)。
     */
    private static ComplexityResult countOccurrence() {
        var solution = new tech.qihaizhi.leetcode.array.countoccurrence.Solution();
        return ComplexityAnalyzer.analyze("countOccurrence.search",
                Inputs::sortedIntArray,
                input -> solution.search(input, input.length >> 1));
    }

    /**
     * 双哈希表映射，期望 O(N)。
     * 两个字符串完全相同时不触发提前返回，才能测到完整遍历。
     */
    private static ComplexityResult isomorphicString() {
        var solution = new tech.qihaizhi.leetcode.string.isomorphic.Solution();
        return ComplexityAnalyzer.analyze("isomorphicString.isIsomorphic",
                size -> {
                    String value = Inputs.randomLowerCaseString(size);
                    return new String[]{value, value};
                },
                pair -> solution.isIsomorphic(pair[0], pair[1]) ? 1 : 0);
    }

    /**
     * 双指针单调前移，期望 O(N)。
     */
    private static ComplexityResult isSubsequence() {
        var solution = new tech.qihaizhi.leetcode.string.subsequence.Solution();
        return ComplexityAnalyzer.analyze("isSubString.isSubsequence",
                size -> new String[]{Inputs.randomLowerCaseString(size), Inputs.randomLowerCaseString(size)},
                pair -> solution.isSubsequence(pair[0], pair[1]) ? 1 : 0);
    }

    /**
     * 每次 push 都对辅助栈做插入排序：单次 O(N)，连续 N 次共 O(N^2)。
     */
    private static ComplexityResult minStackPush() {
        return ComplexityAnalyzer.analyze("MinStackWithOrderedSupportStack.push x N", 256, 8_192,
                Inputs::sortedIntArray,
                values -> {
                    var stack = new tech.qihaizhi.leetcode.stack.minstack.MinStackWithOrderedSupportStack();
                    for (int value : values) {
                        stack.push(value);
                    }
                    return stack.min();
                });
    }
}
