package com.lambda.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.*;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 练习08: 并行流
 *
 * 并行流利用多核处理器并行处理数据
 *
 * 学习目标:
 * - 创建和使用并行流
 * - 理解并行流的适用场景
 * - 避免并行流的常见陷阱
 */
@DisplayName("Exercise 08: 并行流")
public class Exercise08_ParallelStream {

    // ==================== 创建并行流 ====================

    @Test
    @DisplayName("8.1 创建并行流")
    public void test_01_createParallelStream() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // TODO: 从集合创建并行流
        // 提示: parallelStream() 或 stream().parallel()
        Stream<Integer> parallelStream1 = null;

        // TODO: 将顺序流转换为并行流
        Stream<Integer> parallelStream2 = null;

        // 验证代码
        assertThat(parallelStream1.isParallel()).isTrue();
        assertThat(parallelStream2.isParallel()).isTrue();
    }

    @Test
    @DisplayName("8.2 并行流与顺序流的转换")
    public void test_02_sequentialAndParallel() {
        List<Integer> numbers = IntStream.rangeClosed(1, 100).boxed().toList();

        // TODO: 先并行处理，然后转为顺序收集
        // 这在需要保持结果顺序时很有用
        // 提示: parallelStream()...sequential()...collect()
        List<Integer> result = null;

        // 验证代码 - 结果应该是有序的
        assertThat(result).hasSize(100);
        assertThat(result.get(0)).isEqualTo(1);
        assertThat(result.get(99)).isEqualTo(100);
    }

    // ==================== 并行计算 ====================

    @Test
    @DisplayName("8.3 并行求和")
    public void test_03_parallelSum() {
        List<Integer> numbers = IntStream.rangeClosed(1, 1000).boxed().toList();

        // TODO: 使用并行流计算总和
        long sum = 0;

        // 验证代码
        assertThat(sum).isEqualTo(500500L); // 1+2+...+1000
    }

    @Test
    @DisplayName("8.4 并行归约")
    public void test_04_parallelReduce() {
        List<Integer> numbers = IntStream.rangeClosed(1, 10).boxed().toList();

        // TODO: 使用并行流计算阶乘
        // 注意：并行reduce需要满足结合律
        // 提示: reduce(identity, accumulator, combiner)
        long factorial = 0;

        // 验证代码
        assertThat(factorial).isEqualTo(3628800L); // 10!
    }

    // ==================== 线程安全 ====================

    @Test
    @DisplayName("8.5 并行流中使用线程安全集合")
    public void test_05_threadSafeCollection() {
        List<Integer> numbers = IntStream.rangeClosed(1, 1000).boxed().toList();

        // TODO: 并行过滤偶数，收集到线程安全的Set
        // 方法1: 使用Collectors.toConcurrentMap或toCollection配合ConcurrentHashMap
        // 方法2: 直接使用collect(Collectors.toSet())，它是线程安全的
        Set<Integer> evens = null;

        // 验证代码
        assertThat(evens).hasSize(500);
        assertThat(evens).allMatch(n -> n % 2 == 0);
    }

    @Test
    @DisplayName("8.6 使用原子变量")
    public void test_06_atomicVariables() {
        List<Integer> numbers = IntStream.rangeClosed(1, 100).boxed().toList();
        AtomicInteger counter = new AtomicInteger(0);

        // TODO: 并行统计偶数的数量，使用AtomicInteger
        // 提示: parallelStream().filter(...).forEach(n -> counter.incrementAndGet())
        // 注意: 这只是演示，实际中应该用count()

        // 验证代码
        assertThat(counter.get()).isEqualTo(50);
    }

    // ==================== 并行流陷阱 ====================

    @Test
    @DisplayName("8.7 避免共享可变状态")
    public void test_07_avoidSharedMutableState() {
        // 错误示例 - 不要这样做！
        // List<Integer> results = new ArrayList<>(); // 非线程安全
        // numbers.parallelStream().forEach(n -> results.add(n)); // 竞态条件

        List<Integer> numbers = IntStream.rangeClosed(1, 1000).boxed().toList();

        // TODO: 正确方式 - 使用collect而不是forEach配合外部集合
        List<Integer> correctResults = null;

        // 验证代码
        assertThat(correctResults).hasSize(1000);
    }

    @Test
    @DisplayName("8.8 forEachOrdered - 保持顺序")
    public void test_08_forEachOrdered() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> results = Collections.synchronizedList(new ArrayList<>());

        // TODO: 使用forEachOrdered保持处理顺序
        // 提示: parallelStream().forEachOrdered(...)

        // 验证代码
        assertThat(results).containsExactly(1, 2, 3, 4, 5);
    }

    // ==================== 性能考虑 ====================

    @Test
    @DisplayName("8.9 并行流性能 - 数据源影响")
    public void test_09_dataSourcePerformance() {
        // 好的并行源: ArrayList, IntStream.range, 数组
        // 差的并行源: LinkedList, Stream.iterate (因为不易分割)

        // ArrayList - 容易分割
        List<Integer> arrayList = new ArrayList<>(IntStream.rangeClosed(1, 1000).boxed().toList());

        // LinkedList - 难以分割
        List<Integer> linkedList = new LinkedList<>(arrayList);

        // TODO: 对ArrayList使用并行流处理
        long sumFromArrayList = 0;

        // 验证代码
        assertThat(sumFromArrayList).isEqualTo(500500L);
    }

    @Test
    @DisplayName("8.10 findAny vs findFirst 在并行流中的区别")
    public void test_10_findAnyVsFindFirst() {
        List<Integer> numbers = IntStream.rangeClosed(1, 100).boxed().toList();

        // findFirst在并行流中保证返回第一个元素
        // findAny在并行流中可能返回任意匹配元素（更快）

        // TODO: 使用并行流找到第一个大于50的偶数
        // 用findFirst保证结果稳定
        Optional<Integer> first = null;

        // 验证代码
        assertThat(first).contains(52); // 第一个>50的偶数
    }

    // ==================== 实际应用 ====================

    @Test
    @DisplayName("8.11 并行处理大量数据")
    public void test_11_parallelProcessing() {
        // 模拟处理大量数据
        List<String> data = IntStream.rangeClosed(1, 10000)
                .mapToObj(i -> "item" + i)
                .toList();

        // TODO: 并行过滤包含"999"的项目，转换为大写
        List<String> processed = null;

        // 验证代码
        // 应该包含: item999, item9990, item9991, ..., item9999
        assertThat(processed).hasSize(11);
        assertThat(processed).allMatch(s -> s.contains("999"));
        assertThat(processed).allMatch(s -> s.equals(s.toUpperCase()));
    }

    @Test
    @DisplayName("8.12 并行分组")
    public void test_12_parallelGrouping() {
        List<Integer> numbers = IntStream.rangeClosed(1, 1000).boxed().toList();

        // TODO: 并行按奇偶分组
        // 提示: 使用groupingByConcurrent获得更好的并行性能
        Map<Boolean, List<Integer>> grouped = null;

        // 验证代码
        assertThat(grouped.get(true)).hasSize(500);   // 奇数
        assertThat(grouped.get(false)).hasSize(500);  // 偶数
    }

    @Test
    @DisplayName("8.13 综合练习 - 并行数据处理管道")
    public void test_13_comprehensive() {
        record Transaction(String id, String type, double amount) {}

        List<Transaction> transactions = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            String type = i % 3 == 0 ? "PURCHASE" : (i % 3 == 1 ? "REFUND" : "TRANSFER");
            transactions.add(new Transaction("TX" + i, type, (i % 100) + 1.0));
        }

        // TODO: 并行处理以下需求
        // 1. 过滤出PURCHASE类型的交易
        // 2. 计算总金额
        double totalPurchase = 0;

        // TODO: 按类型分组统计每种类型的交易数量
        Map<String, Long> countByType = null;

        // 验证代码
        assertThat(totalPurchase).isGreaterThan(0);
        assertThat(countByType).containsKeys("PURCHASE", "REFUND", "TRANSFER");
    }
}
