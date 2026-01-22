package com.lambda.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 练习01: Lambda基础语法
 *
 * Lambda表达式的基本形式: (参数) -> 表达式 或 (参数) -> { 语句; }
 *
 * 学习目标:
 * - 理解Lambda表达式的基本语法
 * - 掌握无参、单参、多参Lambda的写法
 * - 理解Lambda与匿名内部类的关系
 */
@DisplayName("Exercise 01: Lambda基础语法")
public class Exercise01_BasicLambda {

    @Test
    @DisplayName("1.1 创建一个无参数的Runnable Lambda")
    public void test_01_noParamLambda() {
        // 目标: 创建一个Runnable，执行时将flag设置为true
        final boolean[] flag = {false};

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: () -> { ... }
        Runnable runnable = () -> flag[0] = true;

        // 验证代码
        runnable.run();
        assertThat(flag[0]).isTrue();
    }

    @Test
    @DisplayName("1.2 创建一个单参数的Lambda进行字符串转换")
    public void test_02_singleParamLambda() {
        // 目标: 创建一个Lambda，将字符串转换为大写

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: 单参数时可以省略括号 s -> ...
        java.util.function.Function<String, String> toUpperCase = s -> s.toUpperCase();

        // 验证代码
        assertThat(toUpperCase.apply("hello")).isEqualTo("HELLO");
        assertThat(toUpperCase.apply("world")).isEqualTo("WORLD");
    }

    @Test
    @DisplayName("1.3 创建一个双参数的Lambda进行数值计算")
    public void test_03_twoParamLambda() {
        // 目标: 创建一个Lambda，计算两个整数的和

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: (a, b) -> ...
        BiFunction<Integer, Integer, Integer> add = (a,b) -> a + b;

        // 验证代码
        assertThat(add.apply(3, 5)).isEqualTo(8);
        assertThat(add.apply(-1, 1)).isEqualTo(0);
    }

    @Test
    @DisplayName("1.4 使用Lambda实现Comparator对字符串按长度排序")
    public void test_04_comparatorLambda() {
        // 目标: 创建一个Comparator，按字符串长度升序排序
        List<String> words = Arrays.asList("banana", "apple", "kiwi", "strawberry");

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: (s1, s2) -> ... 比较s1.length()和s2.length()
        Comparator<String> byLength = (s1, s2) -> s1.length() - s2.length();

        // 验证代码
        words.sort(byLength);
        assertThat(words).containsExactly("kiwi", "apple", "banana", "strawberry");
    }

    @Test
    @DisplayName("1.5 使用Lambda表达式实现多行逻辑")
    public void test_05_multiLineLambda() {
        // 目标: 创建一个Lambda，计算字符串中元音字母的数量

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: 使用大括号 { } 包含多行代码，需要显式return
        java.util.function.Function<String, Integer> countVowels = s -> (int)s.toUpperCase().chars()
        .filter(c -> "AEIOU".indexOf(c) >= 0).count();

        // 验证代码
        assertThat(countVowels.apply("hello")).isEqualTo(2);      // e, o
        assertThat(countVowels.apply("AEIOU")).isEqualTo(5);      // A, E, I, O, U
        assertThat(countVowels.apply("rhythm")).isEqualTo(0);     // 无元音
    }

    @Test
    @DisplayName("1.6 Lambda捕获外部变量")
    public void test_06_capturingLambda() {
        // 目标: Lambda可以捕获外部的effectively final变量
        String prefix = "Hello, ";

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: 使用prefix变量拼接name
        java.util.function.Function<String, String> greeter = s -> prefix + s;

        // 验证代码
        assertThat(greeter.apply("World")).isEqualTo("Hello, World");
        assertThat(greeter.apply("Lambda")).isEqualTo("Hello, Lambda");
    }

    @Test
    @DisplayName("1.7 使用Lambda替换匿名内部类")
    public void test_07_replaceAnonymousClass() {
        // 目标: 将匿名内部类改写为Lambda表达式

        // 原始匿名内部类写法（仅供参考）:
        // BinaryOperator<Integer> multiplyOld = new BinaryOperator<Integer>() {
        //     @Override
        //     public Integer apply(Integer a, Integer b) {
        //         return a * b;
        //     }
        // };

        // TODO: 将下面的null替换为等价的Lambda表达式
        BinaryOperator<Integer> multiply = (a,b) -> a * b;;

        // 验证代码
        assertThat(multiply.apply(3, 4)).isEqualTo(12);
        assertThat(multiply.apply(7, 8)).isEqualTo(56);
    }

    @Test
    @DisplayName("1.8 Lambda类型推断")
    public void test_08_typeInference() {
        // 目标: 理解Lambda的类型推断，不需要显式声明参数类型
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9);

        // TODO: 将下面的null替换为Lambda表达式
        // 提示: 实现降序排序，不需要声明参数类型
        Comparator<Integer> descending = (a, b) -> b - a;

        // 验证代码
        numbers.sort(descending);
        assertThat(numbers).containsExactly(9, 8, 5, 2, 1);
    }
}
