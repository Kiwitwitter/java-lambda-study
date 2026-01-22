package com.lambda.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 练习07: Optional类
 *
 * Optional是Java 8引入的用于处理null的容器类
 *
 * 学习目标:
 * - 创建Optional对象
 * - 安全地获取值
 * - 链式转换和过滤
 * - 避免常见的Optional反模式
 */
@DisplayName("Exercise 07: Optional类")
public class Exercise07_Optional {

    // ==================== 创建Optional ====================

    @Test
    @DisplayName("7.1 创建Optional - of/ofNullable/empty")
    public void test_01_createOptional() {
        // TODO: 创建包含"hello"的Optional
        Optional<String> present = null;

        // TODO: 创建空的Optional
        Optional<String> empty = null;

        // TODO: 创建可能为空的Optional（使用ofNullable）
        String nullValue = null;
        Optional<String> maybeEmpty = null;

        // 验证代码
        assertThat(present).isPresent();
        assertThat(present.get()).isEqualTo("hello");
        assertThat(empty).isEmpty();
        assertThat(maybeEmpty).isEmpty();
    }

    // ==================== 获取值 ====================

    @Test
    @DisplayName("7.2 orElse - 获取值或默认值")
    public void test_02_orElse() {
        Optional<String> present = Optional.of("hello");
        Optional<String> empty = Optional.empty();

        // TODO: 获取值，如果为空返回"default"
        String value1 = null;
        String value2 = null;

        // 验证代码
        assertThat(value1).isEqualTo("hello");
        assertThat(value2).isEqualTo("default");
    }

    @Test
    @DisplayName("7.3 orElseGet - 懒加载默认值")
    public void test_03_orElseGet() {
        Optional<String> empty = Optional.empty();
        int[] callCount = {0};

        // 模拟昂贵的默认值计算
        String expensiveDefault = "expensive";

        // TODO: 使用orElseGet，只有在需要时才计算默认值
        // 提示: orElseGet(() -> { callCount[0]++; return expensiveDefault; })
        String value = null;

        // 验证代码
        assertThat(value).isEqualTo("expensive");
        assertThat(callCount[0]).isEqualTo(1);

        // 对比: orElse 总会执行默认值表达式
        Optional<String> present = Optional.of("hello");
        String value2 = present.orElseGet(() -> {
            callCount[0]++;
            return expensiveDefault;
        });
        assertThat(callCount[0]).isEqualTo(1); // 不应该再增加
    }

    @Test
    @DisplayName("7.4 orElseThrow - 为空时抛出异常")
    public void test_04_orElseThrow() {
        Optional<String> empty = Optional.empty();

        // TODO: 为空时抛出IllegalStateException
        // 提示: orElseThrow(() -> new IllegalStateException("message"))
        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalStateException.class,
                () -> {
                    // 写在这里
                }
        );
    }

    // ==================== 转换操作 ====================

    @Test
    @DisplayName("7.5 map - 转换值")
    public void test_05_map() {
        Optional<String> name = Optional.of("  Alice  ");

        // TODO: 使用map进行链式转换：去空格 -> 转大写 -> 获取长度
        // 提示: map返回Optional，可以链式调用
        Optional<Integer> length = null;

        // 验证代码
        assertThat(length).contains(5); // "ALICE".length()
    }

    @Test
    @DisplayName("7.6 flatMap - 处理嵌套Optional")
    public void test_06_flatMap() {
        record Address(String city) {}
        record Person(String name, Optional<Address> address) {}

        Person personWithAddress = new Person("Alice", Optional.of(new Address("Beijing")));
        Person personWithoutAddress = new Person("Bob", Optional.empty());

        // TODO: 安全地获取城市名称
        // 如果用map会得到Optional<Optional<String>>，需要用flatMap
        // 提示: person.address().flatMap(...)
        Optional<String> city1 = null;
        Optional<String> city2 = null;

        // 验证代码
        assertThat(city1).contains("Beijing");
        assertThat(city2).isEmpty();
    }

    @Test
    @DisplayName("7.7 filter - 条件过滤")
    public void test_07_filter() {
        Optional<Integer> number = Optional.of(42);

        // TODO: 只保留偶数，否则返回空Optional
        Optional<Integer> evenOnly = null;

        // TODO: 只保留大于100的数，否则返回空Optional
        Optional<Integer> greaterThan100 = null;

        // 验证代码
        assertThat(evenOnly).contains(42);
        assertThat(greaterThan100).isEmpty();
    }

    // ==================== 条件执行 ====================

    @Test
    @DisplayName("7.8 ifPresent - 存在时执行操作")
    public void test_08_ifPresent() {
        Optional<String> name = Optional.of("Alice");
        List<String> results = new ArrayList<>();

        // TODO: 如果存在，将值添加到results列表
        // 提示: ifPresent(consumer)

        // 验证代码
        assertThat(results).containsExactly("Alice");
    }

    @Test
    @DisplayName("7.9 ifPresentOrElse - 存在或不存在时执行操作")
    public void test_09_ifPresentOrElse() {
        Optional<String> present = Optional.of("Alice");
        Optional<String> empty = Optional.empty();
        List<String> results = new ArrayList<>();

        // TODO: 存在时添加值，不存在时添加"EMPTY"
        // 提示: ifPresentOrElse(consumer, runnable)

        // 验证代码
        assertThat(results).containsExactly("Alice", "EMPTY");
    }

    // ==================== or方法 (Java 9+) ====================

    @Test
    @DisplayName("7.10 or - 提供备选Optional")
    public void test_10_or() {
        Optional<String> empty = Optional.empty();
        Optional<String> backup = Optional.of("backup");

        // TODO: 如果为空，返回备选Optional
        // 提示: or(() -> backup)
        Optional<String> result = null;

        // 验证代码
        assertThat(result).contains("backup");
    }

    // ==================== 与Stream结合 ====================

    @Test
    @DisplayName("7.11 Optional.stream - 转换为Stream")
    public void test_11_optionalStream() {
        List<Optional<String>> optionals = Arrays.asList(
                Optional.of("a"),
                Optional.empty(),
                Optional.of("b"),
                Optional.empty(),
                Optional.of("c")
        );

        // TODO: 提取所有非空值
        // 提示: flatMap(Optional::stream)
        List<String> values = null;

        // 验证代码
        assertThat(values).containsExactly("a", "b", "c");
    }

    @Test
    @DisplayName("7.12 在Stream中使用Optional")
    public void test_12_optionalInStream() {
        record User(String name, String email) {}

        List<User> users = Arrays.asList(
                new User("Alice", "alice@example.com"),
                new User("Bob", null),
                new User("Charlie", "charlie@example.com")
        );

        // TODO: 获取所有非null的email
        // 提示: 用Optional.ofNullable包装可能为null的值
        List<String> emails = null;

        // 验证代码
        assertThat(emails).containsExactly("alice@example.com", "charlie@example.com");
    }

    // ==================== 最佳实践 ====================

    @Test
    @DisplayName("7.13 避免Optional反模式")
    public void test_13_antiPatterns() {
        Optional<String> name = Optional.of("Alice");

        // 反模式1: 不要用isPresent()后跟get()
        // BAD: if (name.isPresent()) { return name.get(); } else { return "default"; }
        // GOOD: name.orElse("default")

        // 反模式2: 不要对Optional使用null检查
        // BAD: if (name != null && name.isPresent()) { ... }
        // GOOD: 确保Optional本身不为null

        // 反模式3: 不要用Optional作为方法参数
        // BAD: void process(Optional<String> name)
        // GOOD: void process(String name) 或使用重载方法

        // TODO: 使用正确的方式重写以下代码
        // 原代码: if (name.isPresent()) { return name.get().toUpperCase(); } else { return "UNKNOWN"; }
        String result = null;

        // 验证代码
        assertThat(result).isEqualTo("ALICE");
    }

    @Test
    @DisplayName("7.14 综合练习 - 安全的链式调用")
    public void test_14_comprehensive() {
        record Department(String name) {}
        record Employee(String name, Department department) {}
        record Company(String name, Employee ceo) {}

        Company companyWithCeo = new Company("TechCorp",
                new Employee("Alice", new Department("Executive")));
        Company companyWithoutCeo = new Company("StartupCorp", null);

        // TODO: 安全地获取CEO所在部门的名称
        // 如果公司没有CEO或CEO没有部门，返回"N/A"
        // 提示: 使用Optional.ofNullable包装可能为null的值，然后用map/flatMap链式调用
        String dept1 = null;
        String dept2 = null;

        // 验证代码
        assertThat(dept1).isEqualTo("Executive");
        assertThat(dept2).isEqualTo("N/A");
    }

    @Test
    @DisplayName("7.15 Optional与原始类型")
    public void test_15_primitiveOptional() {
        // OptionalInt, OptionalLong, OptionalDouble 用于原始类型

        // TODO: 创建包含42的OptionalInt
        OptionalInt optInt = null;

        // TODO: 创建空的OptionalDouble
        OptionalDouble optDouble = null;

        // 验证代码
        assertThat(optInt.isPresent()).isTrue();
        assertThat(optInt.getAsInt()).isEqualTo(42);
        assertThat(optDouble.isEmpty()).isTrue();
    }
}
