package tech.qihaizhi.leetcode.complexity;

/**
 * 常见的复杂度量级，用于把拟合出的增长指数映射成标准记号。
 */
public enum Complexity {

    CONSTANT("O(1)"),
    LOGARITHMIC("O(logN)"),
    SQUARE_ROOT("O(√N)"),
    LINEAR("O(N)"),
    LINEARITHMIC("O(NlogN)"),
    QUADRATIC("O(N^2)"),
    CUBIC("O(N^3)"),
    EXPONENTIAL("O(2^N)");

    private final String notation;

    Complexity(String notation) {
        this.notation = notation;
    }

    public String notation() {
        return notation;
    }

    @Override
    public String toString() {
        return notation;
    }
}
