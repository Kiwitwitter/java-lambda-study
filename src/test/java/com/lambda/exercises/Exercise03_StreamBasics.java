package com.lambda.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.*;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 练习03: Stream流基础
 *
 * Stream是Java 8引入的用于处理集合的API
 *
 * 学习目标:
 * - 了解Stream的创建方式
 * - 掌握基本的中间操作和终端操作
 * - 理解Stream的惰性求值特性
 */
@DisplayName("Exercise 03: Stream流基础")
public class Exercise03_StreamBasics {

    // ==================== Stream创建 ====================

    @Test
    @DisplayName("3.1 从集合创建Stream")
    public void test_01_streamFromCollection() {
        List<String> list = Arrays.asList("a", "b", "c");

        // TODO: 从list创建Stream并收集为List
        // 提示: list.stream()...collect(Collectors.toList())
        List<String> result = null;

        // 验证代码
        assertThat(result).containsExactly("a", "b", "c");
    }

    @Test
    @DisplayName("3.2 使用Stream.of创建")
    public void test_02_streamOf() {
        // TODO: 使用Stream.of创建包含1,2,3的Stream并收集为List
        List<Integer> result = null;

        // 验证代码
        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("3.3 使用Stream.generate创建无限流")
    public void test_03_streamGenerate() {
        // TODO: 使用Stream.generate创建一个全是"hello"的流，取前5个
        // 提示: Stream.generate(() -> ...).limit(5)
        List<String> result = null;

        // 验证代码
        assertThat(result).containsExactly("hello", "hello", "hello", "hello", "hello");
    }

    @Test
    @DisplayName("3.4 使用Stream.iterate创建序列")
    public void test_04_streamIterate() {
        // TODO: 使用Stream.iterate创建从0开始，每次加2的序列，取前5个
        // 提示: Stream.iterate(seed, operator).limit(n)
        List<Integer> result = null;

        // 验证代码
        assertThat(result).containsExactly(0, 2, 4, 6, 8);
    }

    @Test
    @DisplayName("3.5 使用IntStream.range创建数字范围")
    public void test_05_intStreamRange() {
        // TODO: 创建1到5的整数流（包含1和5），收集为List
        // 提示: IntStream.rangeClosed(1, 5).boxed()
        List<Integer> result = null;

        // 验证代码
        assertThat(result).containsExactly(1, 2, 3, 4, 5);
    }

    // ==================== 基本中间操作 ====================

    @Test
    @DisplayName("3.6 filter - 过滤元素")
    public void test_06_filter() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // TODO: 过滤出所有偶数
        List<Integer> evens = null;

        // 验证代码
        assertThat(evens).containsExactly(2, 4, 6, 8, 10);
    }

    @Test
    @DisplayName("3.7 map - 转换元素")
    public void test_07_map() {
        List<String> words = Arrays.asList("hello", "world", "java");

        // TODO: 将所有单词转换为大写
        List<String> upperCased = null;

        // 验证代码
        assertThat(upperCased).containsExactly("HELLO", "WORLD", "JAVA");
    }

    @Test
    @DisplayName("3.8 mapToInt - 转换为原始类型流")
    public void test_08_mapToInt() {
        List<String> words = Arrays.asList("a", "bb", "ccc", "dddd");

        // TODO: 获取每个单词的长度，计算总和
        // 提示: mapToInt(String::length).sum()
        int totalLength = 0;

        // 验证代码
        assertThat(totalLength).isEqualTo(10); // 1+2+3+4
    }

    @Test
    @DisplayName("3.9 distinct - 去重")
    public void test_09_distinct() {
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 4, 4, 4);

        // TODO: 去除重复元素
        List<Integer> unique = null;

        // 验证代码
        assertThat(unique).containsExactly(1, 2, 3, 4);
    }

    @Test
    @DisplayName("3.10 sorted - 排序")
    public void test_10_sorted() {
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);

        // TODO: 升序排序
        List<Integer> ascending = null;

        // TODO: 降序排序
        // 提示: sorted(Comparator.reverseOrder())
        List<Integer> descending = null;

        // 验证代码
        assertThat(ascending).containsExactly(1, 2, 3, 5, 8, 9);
        assertThat(descending).containsExactly(9, 8, 5, 3, 2, 1);
    }

    @Test
    @DisplayName("3.11 limit和skip - 截取流")
    public void test_11_limitAndSkip() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // TODO: 取前5个元素
        List<Integer> firstFive = null;

        // TODO: 跳过前3个，取剩余的
        List<Integer> skipThree = null;

        // TODO: 跳过前2个，取接下来的3个（分页：第2页，每页3个）
        List<Integer> page = null;

        // 验证代码
        assertThat(firstFive).containsExactly(1, 2, 3, 4, 5);
        assertThat(skipThree).containsExactly(4, 5, 6, 7, 8, 9, 10);
        assertThat(page).containsExactly(3, 4, 5);
    }

    // ==================== 基本终端操作 ====================

    @Test
    @DisplayName("3.12 forEach - 遍历元素")
    public void test_12_forEach() {
        List<Integer> numbers = Arrays.asList(1, 2, 3);
        List<Integer> results = new ArrayList<>();

        // TODO: 使用forEach将每个数字乘以2后添加到results
        // 提示: numbers.stream().forEach(n -> ...)

        // 验证代码
        assertThat(results).containsExactly(2, 4, 6);
    }

    @Test
    @DisplayName("3.13 count - 计数")
    public void test_13_count() {
        List<String> words = Arrays.asList("apple", "banana", "apricot", "cherry", "avocado");

        // TODO: 统计以"a"开头的单词数量
        long count = 0;

        // 验证代码
        assertThat(count).isEqualTo(3);
    }

    @Test
    @DisplayName("3.14 anyMatch/allMatch/noneMatch - 匹配判断")
    public void test_14_matching() {
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10);

        // TODO: 判断是否所有数字都是偶数
        boolean allEven = false;

        // TODO: 判断是否存在大于5的数字
        boolean anyGreaterThan5 = false;

        // TODO: 判断是否没有负数
        boolean noNegative = false;

        // 验证代码
        assertThat(allEven).isTrue();
        assertThat(anyGreaterThan5).isTrue();
        assertThat(noNegative).isTrue();
    }

    @Test
    @DisplayName("3.15 findFirst/findAny - 查找元素")
    public void test_15_finding() {
        List<String> words = Arrays.asList("apple", "banana", "cherry");

        // TODO: 找到第一个以"b"开头的单词
        // 提示: 返回Optional<String>，使用orElse("")处理空情况
        String firstWithB = null;

        // TODO: 找到第一个以"x"开头的单词，不存在时返回"not found"
        String firstWithX = null;

        // 验证代码
        assertThat(firstWithB).isEqualTo("banana");
        assertThat(firstWithX).isEqualTo("not found");
    }

    @Test
    @DisplayName("3.16 reduce - 归约操作")
    public void test_16_reduce() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // TODO: 计算所有数字的乘积
        // 提示: reduce(初始值, (a, b) -> ...)
        int product = 0;

        // TODO: 找出最大值（使用reduce）
        // 提示: reduce((a, b) -> ...) 返回Optional
        int max = 0;

        // 验证代码
        assertThat(product).isEqualTo(120);  // 1*2*3*4*5
        assertThat(max).isEqualTo(5);
    }

    @Test
    @DisplayName("3.17 toArray - 转换为数组")
    public void test_17_toArray() {
        List<String> list = Arrays.asList("a", "b", "c");

        // TODO: 将Stream转换为String数组
        // 提示: toArray(String[]::new)
        String[] array = null;

        // 验证代码
        assertThat(array).containsExactly("a", "b", "c");
    }
}
