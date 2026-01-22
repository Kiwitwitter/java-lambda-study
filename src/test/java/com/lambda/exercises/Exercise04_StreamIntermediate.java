package com.lambda.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.*;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 练习04: Stream中间操作进阶
 *
 * 学习目标:
 * - 掌握flatMap的使用
 * - 理解peek用于调试
 * - 学习自定义排序
 * - 掌握takeWhile/dropWhile (Java 9+)
 */
@DisplayName("Exercise 04: Stream中间操作进阶")
public class Exercise04_StreamIntermediate {

    // ==================== flatMap ====================

    @Test
    @DisplayName("4.1 flatMap - 展平嵌套集合")
    public void test_01_flatMapBasic() {
        List<List<Integer>> nested = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9)
        );

        // TODO: 将嵌套的List展平为单一List
        // 提示: flatMap(list -> list.stream())
        List<Integer> flattened = null;

        // 验证代码
        assertThat(flattened).containsExactly(1, 2, 3, 4, 5, 6, 7, 8, 9);
    }

    @Test
    @DisplayName("4.2 flatMap - 字符串拆分为字符")
    public void test_02_flatMapStrings() {
        List<String> words = Arrays.asList("Hello", "World");

        // TODO: 获取所有不重复的字符（小写），按字母顺序排序
        // 提示: flatMap将每个字符串转换为字符流
        // word.chars() 返回IntStream，需要转换为Character
        List<Character> uniqueChars = null;

        // 验证代码
        assertThat(uniqueChars).containsExactly('d', 'e', 'h', 'l', 'o', 'r', 'w');
    }

    @Test
    @DisplayName("4.3 flatMap - 处理Optional")
    public void test_03_flatMapOptional() {
        List<Optional<String>> optionals = Arrays.asList(
                Optional.of("hello"),
                Optional.empty(),
                Optional.of("world"),
                Optional.empty(),
                Optional.of("java")
        );

        // TODO: 提取所有非空的值
        // 提示: flatMap(opt -> opt.stream()) 或 flatMap(Optional::stream)
        List<String> values = null;

        // 验证代码
        assertThat(values).containsExactly("hello", "world", "java");
    }

    @Test
    @DisplayName("4.4 flatMap - 一对多映射")
    public void test_04_flatMapOneToMany() {
        // 每个人有多个电话号码
        record Person(String name, List<String> phones) {}

        List<Person> people = Arrays.asList(
                new Person("Alice", Arrays.asList("111", "222")),
                new Person("Bob", Arrays.asList("333")),
                new Person("Charlie", Arrays.asList("444", "555", "666"))
        );

        // TODO: 获取所有电话号码的列表
        List<String> allPhones = null;

        // 验证代码
        assertThat(allPhones).containsExactly("111", "222", "333", "444", "555", "666");
    }

    // ==================== 自定义排序 ====================

    @Test
    @DisplayName("4.5 sorted - 多条件排序")
    public void test_05_multipleSort() {
        record Employee(String name, String department, int salary) {}

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "IT", 5000),
                new Employee("Bob", "HR", 4000),
                new Employee("Charlie", "IT", 6000),
                new Employee("David", "HR", 4500),
                new Employee("Eve", "IT", 5000)
        );

        // TODO: 先按部门升序，再按薪资降序
        // 提示: Comparator.comparing(...).thenComparing(...)
        List<String> sortedNames = null;

        // 验证代码
        // HR: David(4500), Bob(4000)
        // IT: Charlie(6000), Alice(5000), Eve(5000)
        assertThat(sortedNames).containsExactly("David", "Bob", "Charlie", "Alice", "Eve");
    }

    @Test
    @DisplayName("4.6 sorted - 处理null值")
    public void test_06_sortWithNull() {
        List<String> words = Arrays.asList("banana", null, "apple", null, "cherry");

        // TODO: 按字母顺序排序，null值放在最后
        // 提示: Comparator.nullsLast(Comparator.naturalOrder())
        List<String> sorted = null;

        // 验证代码
        assertThat(sorted).containsExactly("apple", "banana", "cherry", null, null);
    }

    // ==================== peek调试 ====================

    @Test
    @DisplayName("4.7 peek - 调试流处理过程")
    public void test_07_peek() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<String> log = new ArrayList<>();

        // TODO: 使用peek在每个处理步骤记录日志
        // 处理流程: 过滤偶数 -> 记录"filter: n" -> 乘以2 -> 记录"map: n"
        List<Integer> result = null;

        // 验证代码
        assertThat(result).containsExactly(4, 8);
        assertThat(log).containsExactly("filter: 2", "map: 4", "filter: 4", "map: 8");
    }

    // ==================== takeWhile/dropWhile (Java 9+) ====================

    @Test
    @DisplayName("4.8 takeWhile - 获取满足条件的前缀元素")
    public void test_08_takeWhile() {
        List<Integer> numbers = Arrays.asList(2, 4, 6, 7, 8, 10, 12);

        // TODO: 获取连续的偶数，直到遇到第一个奇数为止
        // 提示: takeWhile(n -> n % 2 == 0)
        List<Integer> evensPrefix = null;

        // 验证代码
        assertThat(evensPrefix).containsExactly(2, 4, 6);
    }

    @Test
    @DisplayName("4.9 dropWhile - 跳过满足条件的前缀元素")
    public void test_09_dropWhile() {
        List<Integer> numbers = Arrays.asList(2, 4, 6, 7, 8, 10, 12);

        // TODO: 跳过连续的偶数，从第一个奇数开始获取
        // 提示: dropWhile(n -> n % 2 == 0)
        List<Integer> afterOdd = null;

        // 验证代码
        assertThat(afterOdd).containsExactly(7, 8, 10, 12);
    }

    // ==================== 复合操作 ====================

    @Test
    @DisplayName("4.10 综合练习 - 数据处理管道")
    public void test_10_dataPipeline() {
        record Order(String product, int quantity, double price) {}

        List<Order> orders = Arrays.asList(
                new Order("Apple", 10, 1.5),
                new Order("Banana", 5, 0.8),
                new Order("Apple", 8, 1.5),
                new Order("Orange", 12, 2.0),
                new Order("Banana", 3, 0.8),
                new Order("Apple", 15, 1.5)
        );

        // TODO: 计算每种产品的总销售额，返回销售额最高的产品名称
        // 步骤:
        // 1. 按产品分组
        // 2. 计算每种产品的总销售额 (quantity * price)
        // 3. 找出销售额最高的产品
        // 提示: Collectors.groupingBy, Collectors.summingDouble
        String topProduct = null;

        // 验证代码
        // Apple: (10+8+15) * 1.5 = 49.5
        // Banana: (5+3) * 0.8 = 6.4
        // Orange: 12 * 2.0 = 24.0
        assertThat(topProduct).isEqualTo("Apple");
    }

    @Test
    @DisplayName("4.11 flatMapToInt - 统计数值")
    public void test_11_flatMapToInt() {
        List<String> sentences = Arrays.asList(
                "Hello World",
                "Java Lambda Stream",
                "Functional Programming"
        );

        // TODO: 计算所有单词长度的平均值
        // 提示: 先按空格分割，展平，然后mapToInt求长度
        double avgLength = 0.0;

        // 验证代码
        // 单词: Hello(5), World(5), Java(4), Lambda(6), Stream(6),
        //       Functional(10), Programming(11)
        // 平均: (5+5+4+6+6+10+11) / 7 ≈ 6.71
        assertThat(avgLength).isCloseTo(6.71, org.assertj.core.data.Offset.offset(0.01));
    }
}
