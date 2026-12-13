# LeetCode-Java

Java version solutions of LeetCode

## 项目结构

单 Maven 模块，每道题一个包，按题型归类：

```
src/main/java/tech/qihaizhi/leetcode
├── common/      公共数据结构（ListNode、Node）
├── array/       数组
├── string/      字符串
├── stack/       栈
├── queue/       队列
├── linkedlist/  链表
└── math/        数学与数字
```

每个题目包内包含：

- `Main`：可直接运行，打印各用例的输入输出
- `*Solution`：一个或多个解法实现

`src/test/java` 下的同包 `*Test` 类是 JUnit 5 断言测试，与 `Main` 互补。

## 新增一道题

1. 在对应题型包下新建题目包，例如 `array/twosum`
2. 编写 `Solution` 与 `Main`
3. 在 `src/test/java` 的同名包路径下编写 `TwoSumTest`

不需要新建 `pom.xml`，也不需要复制 `log4j2.xml`。

## 复杂度分析

`complexity` 包用实测法估算复杂度：在成倍递增的输入规模上计时，对 log(耗时) 与 log(规模) 做最小二乘，斜率即增长指数，再映射到 O 记号。

运行 `tech.qihaizhi.leetcode.complexity.ComplexityMain` 可批量输出现有题解的复杂度，例如：

```text
runningSum.runningSum 当前复杂度:O(N) [拟合指数 1.01, 规模 1000..1024000, 耗时 458ns..533.3us]
MinStackWithOrderedSupportStack.push x N 当前复杂度:O(N^2) [拟合指数 2.02, 规模 256..8192, 耗时 10.3us..11.6ms]
```

给新题目接上分析只需一次调用：

```java
ComplexityResult result = ComplexityAnalyzer.analyze(
        "myAlgorithm",
        Inputs::randomIntArray,                 // 按规模生成输入
        input -> solution.myAlgorithm(input));  // 被测方法，返回 long
log.info(result.summary());
```

它衡量的是最坏情况下的渐近趋势，使用时有三个前提：输入构造必须能触发完整执行（随机串会让 `isIsomorphic` 提前返回，实测成 O(1)）；分配密集型的解法会被 GC 拉高指数；O(N) 与 O(NlogN) 的指数仅差约 0.1，存在混淆可能。

## 构建与测试

```bash
mvn test
```
