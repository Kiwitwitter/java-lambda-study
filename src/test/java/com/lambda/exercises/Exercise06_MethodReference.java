package com.lambda.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 练习06: 方法引用
 *
 * 方法引用是Lambda表达式的简洁写法，有四种形式:
 * 1. 静态方法引用: ClassName::staticMethod
 * 2. 实例方法引用（特定对象）: instance::instanceMethod
 * 3. 实例方法引用（任意对象）: ClassName::instanceMethod
 * 4. 构造方法引用: ClassName::new
 */
@DisplayName("Exercise 06: 方法引用")
public class Exercise06_MethodReference {

    // ==================== 静态方法引用 ====================

    @Test
    @DisplayName("6.1 静态方法引用 - Integer.parseInt")
    public void test_01_staticMethodRef() {
        List<String> numbers = Arrays.asList("1", "2", "3", "4", "5");

        // TODO: 使用方法引用将字符串转换为整数
        // 提示: Integer::parseInt 等价于 s -> Integer.parseInt(s)
        List<Integer> ints = null;

        // 验证代码
        assertThat(ints).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    @DisplayName("6.2 静态方法引用 - Math.abs")
    public void test_02_staticMethodRef_math() {
        List<Integer> numbers = Arrays.asList(-5, 3, -8, 1, -2);

        // TODO: 使用方法引用获取绝对值
        List<Integer> absolutes = null;

        // 验证代码
        assertThat(absolutes).containsExactly(5, 3, 8, 1, 2);
    }

    @Test
    @DisplayName("6.3 静态方法引用 - 自定义静态方法")
    public void test_03_customStaticMethod() {
        List<String> words = Arrays.asList("hello", "world", "java");

        // 静态辅助方法
        // TODO: 使用Exercise06_MethodReference::reverse方法引用
        List<String> reversed = null;

        // 验证代码
        assertThat(reversed).containsExactly("olleh", "dlrow", "avaj");
    }

    // 辅助静态方法
    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    // ==================== 特定实例的方法引用 ====================

    @Test
    @DisplayName("6.4 特定实例方法引用")
    public void test_04_boundInstanceMethod() {
        String prefix = "Hello, ";
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        // TODO: 使用prefix对象的concat方法引用
        // 提示: prefix::concat 等价于 s -> prefix.concat(s)
        List<String> greetings = null;

        // 验证代码
        assertThat(greetings).containsExactly("Hello, Alice", "Hello, Bob", "Hello, Charlie");
    }

    @Test
    @DisplayName("6.5 特定实例方法引用 - 集合操作")
    public void test_05_boundInstanceMethod_collection() {
        Set<String> validNames = new HashSet<>(Arrays.asList("Alice", "Bob", "Charlie"));
        List<String> names = Arrays.asList("Alice", "David", "Bob", "Eve");

        // TODO: 使用validNames的contains方法引用过滤有效名字
        List<String> valid = null;

        // 验证代码
        assertThat(valid).containsExactly("Alice", "Bob");
    }

    // ==================== 任意实例的方法引用 ====================

    @Test
    @DisplayName("6.6 任意实例方法引用 - String::toUpperCase")
    public void test_06_unboundInstanceMethod() {
        List<String> words = Arrays.asList("hello", "world", "java");

        // TODO: 使用String::toUpperCase方法引用
        // 提示: String::toUpperCase 等价于 s -> s.toUpperCase()
        List<String> upper = null;

        // 验证代码
        assertThat(upper).containsExactly("HELLO", "WORLD", "JAVA");
    }

    @Test
    @DisplayName("6.7 任意实例方法引用 - String::length")
    public void test_07_unboundInstanceMethod_length() {
        List<String> words = Arrays.asList("a", "bb", "ccc", "dddd");

        // TODO: 使用String::length方法引用
        List<Integer> lengths = null;

        // 验证代码
        assertThat(lengths).containsExactly(1, 2, 3, 4);
    }

    @Test
    @DisplayName("6.8 任意实例方法引用 - 比较方法")
    public void test_08_unboundInstanceMethod_comparator() {
        List<String> words = Arrays.asList("Banana", "apple", "Cherry");

        // TODO: 使用String::compareToIgnoreCase作为Comparator
        // 提示: 对于Comparator<String>，方法签名是 (String, String) -> int
        List<String> sorted = null;

        // 验证代码
        assertThat(sorted).containsExactly("apple", "Banana", "Cherry");
    }

    // ==================== 构造方法引用 ====================

    @Test
    @DisplayName("6.9 构造方法引用 - 无参构造")
    public void test_09_constructorRef_noArg() {
        // TODO: 使用ArrayList::new作为Supplier
        Supplier<List<String>> listFactory = null;

        // 验证代码
        List<String> list1 = listFactory.get();
        List<String> list2 = listFactory.get();
        list1.add("test");
        assertThat(list1).containsExactly("test");
        assertThat(list2).isEmpty();
        assertThat(list1).isNotSameAs(list2);
    }

    @Test
    @DisplayName("6.10 构造方法引用 - 有参构造")
    public void test_10_constructorRef_withArg() {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        // 定义一个简单的类用于测试
        record Greeting(String name) {
            @Override
            public String toString() {
                return "Hello, " + name + "!";
            }
        }

        // TODO: 使用Greeting::new构造方法引用
        // 提示: Function<String, Greeting>
        List<Greeting> greetings = null;

        // 验证代码
        assertThat(greetings.stream().map(Greeting::toString).toList())
                .containsExactly("Hello, Alice!", "Hello, Bob!", "Hello, Charlie!");
    }

    @Test
    @DisplayName("6.11 构造方法引用 - 数组构造")
    public void test_11_arrayConstructorRef() {
        List<String> words = Arrays.asList("a", "b", "c");

        // TODO: 使用String[]::new作为数组生成器
        // 提示: toArray(IntFunction<T[]>)
        String[] array = null;

        // 验证代码
        assertThat(array).containsExactly("a", "b", "c");
    }

    // ==================== 综合练习 ====================

    @Test
    @DisplayName("6.12 综合练习 - 识别并使用方法引用")
    public void test_12_comprehensive() {
        record Person(String name, int age) {}

        List<Person> people = Arrays.asList(
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 20)
        );

        // TODO: 使用方法引用完成以下操作

        // 获取所有人名（使用Person::name）
        List<String> names = null;

        // 按年龄排序（使用Comparator.comparing配合方法引用）
        List<Person> sortedByAge = null;

        // 获取所有人名拼接成字符串，用", "分隔
        String allNames = null;

        // 验证代码
        assertThat(names).containsExactly("Alice", "Bob", "Charlie");
        assertThat(sortedByAge.stream().map(Person::name).toList())
                .containsExactly("Charlie", "Alice", "Bob");
        assertThat(allNames).isEqualTo("Alice, Bob, Charlie");
    }

    @Test
    @DisplayName("6.13 方法引用 vs Lambda - 选择合适的形式")
    public void test_13_methodRefVsLambda() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // 下面两种写法等价，方法引用更简洁
        // Lambda: numbers.stream().map(n -> String.valueOf(n))
        // 方法引用: numbers.stream().map(String::valueOf)

        // TODO: 使用方法引用完成以下转换
        // 整数转字符串
        List<String> strings = null;

        // TODO: 有时Lambda更清晰，比如需要额外参数或操作时
        // 每个数字乘以2再转字符串（这里方法引用不太合适）
        List<String> doubled = null;

        // 验证代码
        assertThat(strings).containsExactly("1", "2", "3", "4", "5");
        assertThat(doubled).containsExactly("2", "4", "6", "8", "10");
    }
}
