package com.lambda.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 练习09: 高级主题
 *
 * 学习目标:
 * - 自定义函数式接口
 * - 闭包和变量捕获
 * - 柯里化和部分应用
 * - 惰性求值
 * - 异常处理
 */
@DisplayName("Exercise 09: 高级主题")
public class Exercise09_AdvancedTopics {

    // ==================== 自定义函数式接口 ====================

    @FunctionalInterface
    interface TriFunction<T, U, V, R> {
        R apply(T t, U u, V v);
    }

    @Test
    @DisplayName("9.1 创建自定义函数式接口")
    public void test_01_customFunctionalInterface() {
        // TODO: 实现TriFunction，计算三个数的和
        TriFunction<Integer, Integer, Integer, Integer> sum3 = null;

        // TODO: 实现TriFunction，拼接三个字符串
        TriFunction<String, String, String, String> concat3 = null;

        // 验证代码
        assertThat(sum3.apply(1, 2, 3)).isEqualTo(6);
        assertThat(concat3.apply("Hello", " ", "World")).isEqualTo("Hello World");
    }

    @FunctionalInterface
    interface ThrowingFunction<T, R, E extends Exception> {
        R apply(T t) throws E;
    }

    @Test
    @DisplayName("9.2 处理受检异常的函数式接口")
    public void test_02_throwingFunctionalInterface() {
        // TODO: 实现一个包装方法，将ThrowingFunction转换为Function
        // 捕获异常并包装为RuntimeException

        ThrowingFunction<String, Integer, Exception> parseInt = Integer::parseInt;

        // 包装函数
        Function<String, Integer> safeParseInt = wrapException(parseInt);

        // 验证代码
        assertThat(safeParseInt.apply("42")).isEqualTo(42);
        org.junit.jupiter.api.Assertions.assertThrows(
                RuntimeException.class,
                () -> safeParseInt.apply("not a number")
        );
    }

    // TODO: 实现这个包装方法
    private <T, R> Function<T, R> wrapException(ThrowingFunction<T, R, Exception> throwing) {
        return null; // 实现这个方法
    }

    // ==================== 闭包和变量捕获 ====================

    @Test
    @DisplayName("9.3 闭包 - 捕获外部变量")
    public void test_03_closure() {
        // Lambda可以捕获外部的effectively final变量
        int multiplier = 3;

        // TODO: 创建一个Function，将输入乘以multiplier
        Function<Integer, Integer> multiplyBy3 = null;

        // 验证代码
        assertThat(multiplyBy3.apply(5)).isEqualTo(15);
        assertThat(multiplyBy3.apply(10)).isEqualTo(30);
    }

    @Test
    @DisplayName("9.4 闭包工厂 - 创建定制的函数")
    public void test_04_closureFactory() {
        // TODO: 实现一个工厂方法，创建加法器
        Function<Integer, Integer> add5 = createAdder(5);
        Function<Integer, Integer> add10 = createAdder(10);

        // 验证代码
        assertThat(add5.apply(3)).isEqualTo(8);
        assertThat(add10.apply(3)).isEqualTo(13);
    }

    // TODO: 实现这个工厂方法
    private Function<Integer, Integer> createAdder(int valueToAdd) {
        return null; // 实现这个方法
    }

    // ==================== 柯里化 ====================

    @Test
    @DisplayName("9.5 柯里化 - 将多参数函数转换为单参数函数链")
    public void test_05_currying() {
        // 普通的双参数函数
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;

        // TODO: 柯里化版本 - 返回一个函数，该函数接受第一个参数，返回另一个函数接受第二个参数
        Function<Integer, Function<Integer, Integer>> curriedAdd = null;

        // 验证代码
        assertThat(curriedAdd.apply(3).apply(5)).isEqualTo(8);

        // 部分应用 - 固定第一个参数
        Function<Integer, Integer> add10 = curriedAdd.apply(10);
        assertThat(add10.apply(5)).isEqualTo(15);
        assertThat(add10.apply(20)).isEqualTo(30);
    }

    @Test
    @DisplayName("9.6 部分应用")
    public void test_06_partialApplication() {
        // TODO: 实现部分应用 - 固定BiFunction的第一个参数
        BiFunction<String, String, String> greet = (greeting, name) -> greeting + ", " + name + "!";

        // 固定greeting参数为"Hello"
        Function<String, String> sayHello = partial(greet, "Hello");

        // 验证代码
        assertThat(sayHello.apply("Alice")).isEqualTo("Hello, Alice!");
        assertThat(sayHello.apply("Bob")).isEqualTo("Hello, Bob!");
    }

    // TODO: 实现部分应用方法
    private <T, U, R> Function<U, R> partial(BiFunction<T, U, R> biFunc, T firstArg) {
        return null; // 实现这个方法
    }

    // ==================== 惰性求值 ====================

    @Test
    @DisplayName("9.7 惰性求值 - Supplier延迟计算")
    public void test_07_lazyEvaluation() {
        int[] computeCount = {0};

        // 模拟昂贵的计算
        Supplier<Integer> expensiveComputation = () -> {
            computeCount[0]++;
            return 42;
        };

        // TODO: 创建一个惰性值包装器
        // 只在第一次调用get()时计算，之后返回缓存值
        Lazy<Integer> lazyValue = new Lazy<>(expensiveComputation);

        // 验证代码
        assertThat(computeCount[0]).isEqualTo(0); // 还没有计算
        assertThat(lazyValue.get()).isEqualTo(42);
        assertThat(computeCount[0]).isEqualTo(1); // 计算了一次
        assertThat(lazyValue.get()).isEqualTo(42);
        assertThat(computeCount[0]).isEqualTo(1); // 没有重复计算
    }

    // TODO: 实现Lazy类
    static class Lazy<T> {
        private final Supplier<T> supplier;
        private T value;
        private boolean computed = false;

        public Lazy(Supplier<T> supplier) {
            this.supplier = supplier;
        }

        public T get() {
            return null; // 实现这个方法
        }
    }

    // ==================== 函数组合 ====================

    @Test
    @DisplayName("9.8 函数组合 - compose和andThen")
    public void test_08_functionComposition() {
        Function<Integer, Integer> multiplyBy2 = x -> x * 2;
        Function<Integer, Integer> add10 = x -> x + 10;

        // TODO: 组合函数：先乘2，再加10
        Function<Integer, Integer> multiplyThenAdd = null;

        // TODO: 组合函数：先加10，再乘2
        Function<Integer, Integer> addThenMultiply = null;

        // 验证代码
        assertThat(multiplyThenAdd.apply(5)).isEqualTo(20);  // 5*2+10 = 20
        assertThat(addThenMultiply.apply(5)).isEqualTo(30); // (5+10)*2 = 30
    }

    @Test
    @DisplayName("9.9 Predicate组合")
    public void test_09_predicateComposition() {
        Predicate<String> isNotEmpty = s -> !s.isEmpty();
        Predicate<String> isShort = s -> s.length() < 10;
        Predicate<String> startsWithA = s -> s.startsWith("A");

        // TODO: 组合：非空 且 短 且 以A开头
        Predicate<String> combined = null;

        // 验证代码
        assertThat(combined.test("Alice")).isTrue();
        assertThat(combined.test("")).isFalse();           // 空
        assertThat(combined.test("Alexander the Great")).isFalse(); // 太长
        assertThat(combined.test("Bob")).isFalse();        // 不以A开头
    }

    // ==================== 高阶函数实用工具 ====================

    @Test
    @DisplayName("9.10 memoization - 函数结果缓存")
    public void test_10_memoization() {
        int[] callCount = {0};

        // 模拟昂贵的计算
        Function<Integer, Integer> expensiveSquare = n -> {
            callCount[0]++;
            return n * n;
        };

        // TODO: 创建一个memoized版本
        Function<Integer, Integer> memoizedSquare = memoize(expensiveSquare);

        // 验证代码
        assertThat(memoizedSquare.apply(5)).isEqualTo(25);
        assertThat(callCount[0]).isEqualTo(1);
        assertThat(memoizedSquare.apply(5)).isEqualTo(25);
        assertThat(callCount[0]).isEqualTo(1); // 没有重复计算
        assertThat(memoizedSquare.apply(3)).isEqualTo(9);
        assertThat(callCount[0]).isEqualTo(2); // 新参数，需要计算
    }

    // TODO: 实现memoize方法
    private <T, R> Function<T, R> memoize(Function<T, R> function) {
        return null; // 实现这个方法
    }

    // ==================== 综合练习 ====================

    @Test
    @DisplayName("9.11 综合练习 - 构建流式API")
    public void test_11_fluentApi() {
        // 使用Lambda构建流式转换管道
        List<String> input = Arrays.asList("  hello  ", "  WORLD  ", "  Java  ");

        // TODO: 创建一个转换管道：trim -> toLowerCase -> 首字母大写
        Function<String, String> pipeline = ((Function<String, String>) String::trim)
                .andThen(String::toLowerCase)
                .andThen(this::capitalize);

        List<String> result = input.stream()
                .map(pipeline)
                .toList();

        // 验证代码
        assertThat(result).containsExactly("Hello", "World", "Java");
    }

    // 辅助方法
    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    @Test
    @DisplayName("9.12 使用Lambda实现策略模式")
    public void test_12_strategyPattern() {
        record Order(double amount) {}

        // TODO: 定义不同的折扣策略
        Function<Order, Double> noDiscount = null;           // 无折扣
        Function<Order, Double> tenPercentOff = null;        // 9折
        Function<Order, Double> twentyPercentOff = null;     // 8折

        Order order = new Order(100.0);

        // 验证代码
        assertThat(noDiscount.apply(order)).isEqualTo(100.0);
        assertThat(tenPercentOff.apply(order)).isEqualTo(90.0);
        assertThat(twentyPercentOff.apply(order)).isEqualTo(80.0);
    }
}
