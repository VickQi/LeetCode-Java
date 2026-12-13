package tech.qihaizhi.leetcode.complexity;

import java.util.concurrent.ThreadLocalRandom;

/**
 * 复杂度分析用的输入生成器。
 */
public final class Inputs {

    private static final char[] LOWERCASE = "abcdefghijklmnopqrstuvwxyz".toCharArray();

    private Inputs() {
    }

    /**
     * 全区间随机整数数组。
     */
    public static int[] randomIntArray(int size) {
        int[] array = new int[size];
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt();
        }
        return array;
    }

    /**
     * 取值落在 [0, size) 内的随机数组，适用于把元素值当索引使用的题目。
     */
    public static int[] randomIndexArray(int size) {
        int[] array = new int[size];
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(size);
        }
        return array;
    }

    /**
     * 0..size-1 的升序数组。
     */
    public static int[] sortedIntArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i;
        }
        return array;
    }

    public static String randomLowerCaseString(int size) {
        char[] chars = new char[size];
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < size; i++) {
            chars[i] = LOWERCASE[random.nextInt(LOWERCASE.length)];
        }
        return new String(chars);
    }
}
