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

## 构建与测试

```bash
mvn test
```
