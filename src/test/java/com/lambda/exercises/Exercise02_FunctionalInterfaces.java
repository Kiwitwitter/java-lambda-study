package com.lambda.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 练习02: 函数式接口
 *
 * Java 8 内置的核心函数式接口:
 * - Predicate<T>: T -> boolean (判断)
 * - Function<T, R>: T -> R (转换)
 * - Consumer<T>: T -> void (消费)
 * - Supplier<T>: () -> T (生产)
 * - UnaryOperator<T>: T -> T (一元操作)
 * - BinaryOperator<T>: (T, T) -> T (二元操作)
 * - BiFunction<T, U, R>: (T, U) -> R (双参数转换)
 * - BiPredicate<T, U>: (T, U) -> boolean (双参数判断)
 */
@DisplayName("Exercise 02: 函数式接口")
public class Exercise02_FunctionalInterfaces {

    // ==================== Predicate ====================

    @Test
    @DisplayName("2.1 Predicate - 判断字符串是否为空")
    public void test_01_predicate_isEmpty() {
        // 目标: 创建一个Predicate，判断字符串是否为空或null

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: 检查 s == null || s.isEmpty()
        Predicate<String> isNullOrEmpty = s -> s == null || s.isEmpty();

        // 验证代码
        assertThat(isNullOrEmpty.test(null)).isTrue();
        assertThat(isNullOrEmpty.test("")).isTrue();
        assertThat(isNullOrEmpty.test("hello")).isFalse();
    }

    @Test
    @DisplayName("2.2 Predicate组合 - 使用and/or/negate")
    public void test_02_predicate_combination() {
        // 目标: 组合多个Predicate
        Predicate<Integer> isPositive = n -> n > 0;
        Predicate<Integer> isEven = n -> n % 2 == 0;

        // TODO: 使用isPositive和isEven组合出新的Predicate
        // 提示: 使用 .and(), .or(), .negate() 方法
        Predicate<Integer> isPositiveAndEven = isPositive.and(isEven);      // 正偶数
        Predicate<Integer> isPositiveOrEven = isPositive.or(isEven);       // 正数或偶数
        Predicate<Integer> isNotPositive = isPositive.negate();          // 非正数

        // 验证代码
        assertThat(isPositiveAndEven.test(4)).isTrue();
        assertThat(isPositiveAndEven.test(3)).isFalse();
        assertThat(isPositiveAndEven.test(-2)).isFalse();

        assertThat(isPositiveOrEven.test(3)).isTrue();    // 正数
        assertThat(isPositiveOrEven.test(-2)).isTrue();   // 偶数
        assertThat(isPositiveOrEven.test(-3)).isFalse();  // 既不是正数也不是偶数

        assertThat(isNotPositive.test(0)).isTrue();
        assertThat(isNotPositive.test(-1)).isTrue();
        assertThat(isNotPositive.test(1)).isFalse();
    }

    // ==================== Function ====================

    @Test
    @DisplayName("2.3 Function - 字符串长度转换")
    public void test_03_function_basic() {
        // 目标: 创建一个Function，获取字符串的长度

        // TODO: 将下面的null替换为Lambda表达式
        Function<String, Integer> stringLength = String::length;

        // 验证代码
        assertThat(stringLength.apply("hello")).isEqualTo(5);
        assertThat(stringLength.apply("")).isEqualTo(0);
    }

    @Test
    @DisplayName("2.4 Function链式调用 - andThen/compose")
    public void test_04_function_chaining() {
        // 目标: 链式组合多个Function
        Function<String, Integer> stringLength = String::length;
        Function<Integer, Integer> doubleIt = n -> n * 2;

        // TODO: 组合上述Function
        // 提示: andThen是先执行自己再执行参数，compose是先执行参数再执行自己
        Function<String, Integer> lengthThenDouble = stringLength.andThen(doubleIt);   // 先取长度，再乘2
        Function<Integer, Integer> doubleThenDouble = doubleIt.andThen(doubleIt);  // 乘2再乘2（乘4）

        // 验证代码
        assertThat(lengthThenDouble.apply("hello")).isEqualTo(10);  // 5 * 2
        assertThat(doubleThenDouble.apply(3)).isEqualTo(12);        // 3 * 2 * 2
    }

    // ==================== Consumer ====================

    @Test
    @DisplayName("2.5 Consumer - 消费数据")
    public void test_05_consumer_basic() {
        // 目标: 创建一个Consumer，将元素添加到列表中
        List<String> results = new ArrayList<>();

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: Consumer没有返回值，使用 results.add(...)
        Consumer<String> addToList = results::add;

        // 验证代码
        addToList.accept("a");
        addToList.accept("b");
        addToList.accept("c");
        assertThat(results).containsExactly("a", "b", "c");
    }

    @Test
    @DisplayName("2.6 Consumer链式调用 - andThen")
    public void test_06_consumer_chaining() {
        // 目标: 链式组合多个Consumer
        List<String> log = new ArrayList<>();

        Consumer<String> logStart = s -> log.add("Start: " + s);
        Consumer<String> logEnd = s -> log.add("End: " + s);

        // TODO: 组合上述Consumer，先执行logStart再执行logEnd
        Consumer<String> logBoth = logStart.andThen(logEnd);

        // 验证代码
        logBoth.accept("Task");
        assertThat(log).containsExactly("Start: Task", "End: Task");
    }

    // ==================== Supplier ====================

    @Test
    @DisplayName("2.7 Supplier - 生产数据")
    public void test_07_supplier_basic() {
        // 目标: 创建一个Supplier，生成默认值

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: Supplier没有参数，直接返回值 () -> ...
        Supplier<String> defaultMessage = () -> "N/A";             // 返回 "N/A"
        Supplier<List<Integer>> emptyList = () -> new ArrayList<>();           // 返回新的空ArrayList

        // 验证代码
        assertThat(defaultMessage.get()).isEqualTo("N/A");
        assertThat(emptyList.get()).isEmpty();
        assertThat(emptyList.get()).isNotSameAs(emptyList.get()); // 每次调用返回新对象
    }

    // ==================== UnaryOperator ====================

    @Test
    @DisplayName("2.8 UnaryOperator - 一元操作")
    public void test_08_unaryOperator() {
        // 目标: UnaryOperator是特殊的Function<T, T>，输入输出类型相同

        // TODO: 将下面的null替换为Lambda表达式
        UnaryOperator<String> addExclamation = s -> s.concat("!");        // 在字符串末尾加 "!"
        UnaryOperator<Integer> square = n -> n * n;               // 计算平方

        // 验证代码
        assertThat(addExclamation.apply("Hello")).isEqualTo("Hello!");
        assertThat(square.apply(5)).isEqualTo(25);
    }

    // ==================== BinaryOperator ====================

    @Test
    @DisplayName("2.9 BinaryOperator - 二元操作")
    public void test_09_binaryOperator() {
        // 目标: BinaryOperator是特殊的BiFunction<T, T, T>

        // TODO: 将下面的null替换为Lambda表达式
        BinaryOperator<Integer> max = (a,b) -> Math.max(a, b);                 // 返回较大的数
        BinaryOperator<String> concat = (a,b) -> a.concat(b);               // 连接两个字符串

        // 验证代码
        assertThat(max.apply(3, 7)).isEqualTo(7);
        assertThat(max.apply(10, 5)).isEqualTo(10);
        assertThat(concat.apply("Hello", "World")).isEqualTo("HelloWorld");
    }

    // ==================== BiFunction & BiPredicate ====================

    @Test
    @DisplayName("2.10 BiFunction - 双参数转换")
    public void test_10_biFunction() {
        // 目标: 创建双参数的转换函数

        // TODO: 将下面的null替换为Lambda表达式
        // 创建一个BiFunction，将姓和名组合成完整姓名
        BiFunction<String, String, String> fullName = (a,b) -> a.concat(" "+ b );

        // 验证代码
        assertThat(fullName.apply("John", "Doe")).isEqualTo("John Doe");
        assertThat(fullName.apply("张", "三")).isEqualTo("张 三");
    }

    @Test
    @DisplayName("2.11 BiPredicate - 双参数判断")
    public void test_11_biPredicate() {
        // 目标: 创建双参数的判断函数

        // TODO: 将下面的null替换为Lambda表达式
        // 判断字符串是否以指定前缀开头
        BiPredicate<String, String> startsWith = (a,b) -> a.startsWith(b);

        // 验证代码
        assertThat(startsWith.test("Hello World", "Hello")).isTrue();
        assertThat(startsWith.test("Hello World", "World")).isFalse();
    }

    // ==================== 原始类型特化版本 ====================

    @Test
    @DisplayName("2.12 原始类型特化 - 避免装箱拆箱")
    public void test_12_primitiveSpecialization() {
        // 目标: 使用原始类型特化版本避免自动装箱

        // TODO: 将下面的null替换为Lambda表达式
        IntPredicate isOdd = n -> n % 2 == 1;                          // 判断是否为奇数
        IntFunction<String> intToString = String::valueOf;             // int转String
        IntUnaryOperator triple = n -> n*3;                     // 乘以3
        IntBinaryOperator subtract = (a,b) -> a - b;                  // 相减

        // 验证代码
        assertThat(isOdd.test(5)).isTrue();
        assertThat(isOdd.test(4)).isFalse();
        assertThat(intToString.apply(42)).isEqualTo("42");
        assertThat(triple.applyAsInt(4)).isEqualTo(12);
        assertThat(subtract.applyAsInt(10, 3)).isEqualTo(7);
    }
}
