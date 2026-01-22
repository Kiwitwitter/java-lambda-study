# Java Lambda Study

Java Lambda表达式学习项目，通过练习题的方式掌握Lambda和Stream API。

## 项目结构

```
java-lambda-study/
├── pom.xml                                    # Maven配置
├── README.md                                  # 项目说明
└── src/test/java/com/lambda/
    ├── exercises/                             # 练习题
    │   ├── Exercise01_BasicLambda.java        # Lambda基础语法
    │   ├── Exercise02_FunctionalInterfaces.java # 函数式接口
    │   ├── Exercise03_StreamBasics.java       # Stream流基础
    │   ├── Exercise04_StreamIntermediate.java # Stream中间操作
    │   ├── Exercise05_Collectors.java         # Collectors收集器
    │   ├── Exercise06_MethodReference.java    # 方法引用
    │   ├── Exercise07_Optional.java           # Optional类
    │   ├── Exercise08_ParallelStream.java     # 并行流
    │   └── Exercise09_AdvancedTopics.java     # 高级主题
    └── solutions/
        └── Solutions.java                     # 参考答案
```

## 环境要求

- Java 17+
- Maven 3.6+

## 如何使用

### 1. 构建项目

```bash
mvn compile
```

### 2. 运行练习

每个练习文件都是独立的JUnit测试类。你可以：

```bash
# 运行所有测试（初始状态会失败，因为需要你填写代码）
mvn test

# 运行特定练习
mvn test -Dtest=Exercise01_BasicLambda

# 运行特定测试方法
mvn test -Dtest=Exercise01_BasicLambda#test_01_noParamLambda
```

### 3. 完成练习

1. 打开练习文件（如 `Exercise01_BasicLambda.java`）
2. 找到 `// TODO:` 注释
3. 将 `null` 替换为正确的Lambda表达式
4. 运行测试验证答案

### 4. 查看答案

如果遇到困难，可以查看 `Solutions.java` 中的参考答案。

## 学习路径

建议按顺序学习：

1. **Exercise01_BasicLambda** - Lambda基础语法
   - 无参、单参、多参Lambda
   - 多行Lambda
   - 变量捕获

2. **Exercise02_FunctionalInterfaces** - 函数式接口
   - Predicate, Function, Consumer, Supplier
   - BiFunction, BinaryOperator
   - 原始类型特化

3. **Exercise03_StreamBasics** - Stream流基础
   - 创建Stream
   - filter, map, distinct, sorted
   - forEach, count, reduce

4. **Exercise04_StreamIntermediate** - Stream中间操作
   - flatMap
   - takeWhile, dropWhile
   - 自定义排序

5. **Exercise05_Collectors** - Collectors收集器
   - toList, toSet, toMap
   - groupingBy, partitioningBy
   - joining, summarizing

6. **Exercise06_MethodReference** - 方法引用
   - 静态方法引用
   - 实例方法引用
   - 构造方法引用

7. **Exercise07_Optional** - Optional类
   - 创建和获取值
   - map, flatMap, filter
   - 最佳实践

8. **Exercise08_ParallelStream** - 并行流
   - 创建并行流
   - 线程安全
   - 性能考虑

9. **Exercise09_AdvancedTopics** - 高级主题
   - 自定义函数式接口
   - 柯里化和部分应用
   - 函数组合
   - Memoization

## IDE支持

推荐使用以下IDE：
- IntelliJ IDEA
- VS Code (配合Java扩展)
- Eclipse

## 练习格式说明

每个测试方法的格式：

```java
@Test
@DisplayName("描述：这个练习的目标")
public void test_XX_exerciseName() {
    // 目标: 说明要达成的效果

    // TODO: 将下面的null替换为Lambda表达式
    // 提示: 一些有用的提示
    SomeType variable = null;  // <-- 你需要修改这里

    // 验证代码 - 不要修改
    assertThat(variable).isEqualTo(expected);
}
```

## Tips

- Lambda表达式的基本形式: `(参数) -> 表达式` 或 `(参数) -> { 语句; }`
- 单参数时可以省略括号: `s -> s.toUpperCase()`
- 方法引用是Lambda的简写: `String::toUpperCase` 等价于 `s -> s.toUpperCase()`
- Stream操作分为中间操作（惰性）和终端操作（触发执行）
