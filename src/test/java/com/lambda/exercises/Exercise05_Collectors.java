package com.lambda.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.*;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 练习05: Collectors收集器
 *
 * Collectors提供了丰富的收集操作:
 * - toList(), toSet(), toMap()
 * - joining()
 * - groupingBy(), partitioningBy()
 * - counting(), summingInt(), averagingInt()
 * - maxBy(), minBy()
 * - mapping(), collectingAndThen()
 */
@DisplayName("Exercise 05: Collectors收集器")
public class Exercise05_Collectors {

    record Person(String name, int age, String city) {}

    private List<Person> getPeople() {
        return Arrays.asList(
                new Person("Alice", 25, "Beijing"),
                new Person("Bob", 30, "Shanghai"),
                new Person("Charlie", 25, "Beijing"),
                new Person("David", 35, "Shanghai"),
                new Person("Eve", 28, "Guangzhou"),
                new Person("Frank", 30, "Beijing")
        );
    }

    // ==================== 基础收集 ====================

    @Test
    @DisplayName("5.1 toList/toSet - 收集到集合")
    public void test_01_toListAndSet() {
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 3, 3);

        // TODO: 收集为List（保留重复）
        List<Integer> list = null;

        // TODO: 收集为Set（去除重复）
        Set<Integer> set = null;

        // 验证代码
        assertThat(list).containsExactly(1, 2, 2, 3, 3, 3);
        assertThat(set).containsExactlyInAnyOrder(1, 2, 3);
    }

    @Test
    @DisplayName("5.2 toMap - 收集到Map")
    public void test_02_toMap() {
        List<Person> people = getPeople();

        // TODO: 创建姓名到年龄的映射 (name -> age)
        // 提示: Collectors.toMap(keyMapper, valueMapper)
        Map<String, Integer> nameToAge = null;

        // 验证代码
        assertThat(nameToAge).containsEntry("Alice", 25);
        assertThat(nameToAge).containsEntry("Bob", 30);
        assertThat(nameToAge).hasSize(6);
    }

    @Test
    @DisplayName("5.3 toMap - 处理键冲突")
    public void test_03_toMapMerge() {
        List<Person> people = getPeople();

        // TODO: 创建城市到人数的映射，同一城市的人数累加
        // 提示: Collectors.toMap(keyMapper, valueMapper, mergeFunction)
        // 每个人计为1，冲突时相加
        Map<String, Integer> cityCount = null;

        // 验证代码
        assertThat(cityCount).containsEntry("Beijing", 3);
        assertThat(cityCount).containsEntry("Shanghai", 2);
        assertThat(cityCount).containsEntry("Guangzhou", 1);
    }

    // ==================== 字符串操作 ====================

    @Test
    @DisplayName("5.4 joining - 字符串连接")
    public void test_04_joining() {
        List<String> words = Arrays.asList("Java", "Lambda", "Stream");

        // TODO: 用逗号连接
        String joined = null;

        // TODO: 用" | "连接，并加上前缀"["和后缀"]"
        // 提示: Collectors.joining(delimiter, prefix, suffix)
        String formatted = null;

        // 验证代码
        assertThat(joined).isEqualTo("Java,Lambda,Stream");
        assertThat(formatted).isEqualTo("[Java | Lambda | Stream]");
    }

    // ==================== 分组操作 ====================

    @Test
    @DisplayName("5.5 groupingBy - 简单分组")
    public void test_05_groupingBySimple() {
        List<Person> people = getPeople();

        // TODO: 按城市分组
        Map<String, List<Person>> byCity = null;

        // 验证代码
        assertThat(byCity.get("Beijing")).hasSize(3);
        assertThat(byCity.get("Shanghai")).hasSize(2);
        assertThat(byCity.get("Guangzhou")).hasSize(1);
    }

    @Test
    @DisplayName("5.6 groupingBy - 分组后计数")
    public void test_06_groupingByCount() {
        List<Person> people = getPeople();

        // TODO: 按城市分组并计数
        // 提示: groupingBy(classifier, downstream)，downstream使用counting()
        Map<String, Long> countByCity = null;

        // 验证代码
        assertThat(countByCity).containsEntry("Beijing", 3L);
        assertThat(countByCity).containsEntry("Shanghai", 2L);
    }

    @Test
    @DisplayName("5.7 groupingBy - 分组后取平均值")
    public void test_07_groupingByAverage() {
        List<Person> people = getPeople();

        // TODO: 计算每个城市的平均年龄
        // 提示: groupingBy配合averagingInt
        Map<String, Double> avgAgeByCity = null;

        // 验证代码
        // Beijing: (25+25+30)/3 = 26.67
        assertThat(avgAgeByCity.get("Beijing")).isCloseTo(26.67, org.assertj.core.data.Offset.offset(0.01));
        // Shanghai: (30+35)/2 = 32.5
        assertThat(avgAgeByCity.get("Shanghai")).isEqualTo(32.5);
    }

    @Test
    @DisplayName("5.8 groupingBy - 分组后收集名字")
    public void test_08_groupingByMapping() {
        List<Person> people = getPeople();

        // TODO: 按城市分组，只收集人名列表
        // 提示: groupingBy配合mapping(Person::name, toList())
        Map<String, List<String>> namesByCity = null;

        // 验证代码
        assertThat(namesByCity.get("Beijing")).containsExactlyInAnyOrder("Alice", "Charlie", "Frank");
        assertThat(namesByCity.get("Shanghai")).containsExactlyInAnyOrder("Bob", "David");
    }

    @Test
    @DisplayName("5.9 groupingBy - 多级分组")
    public void test_09_nestedGrouping() {
        List<Person> people = getPeople();

        // TODO: 先按城市分组，再按年龄分组
        // 提示: groupingBy(classifier1, groupingBy(classifier2))
        Map<String, Map<Integer, List<Person>>> byCityThenAge = null;

        // 验证代码
        assertThat(byCityThenAge.get("Beijing").get(25)).hasSize(2);  // Alice, Charlie
        assertThat(byCityThenAge.get("Beijing").get(30)).hasSize(1);  // Frank
    }

    // ==================== 分区操作 ====================

    @Test
    @DisplayName("5.10 partitioningBy - 二分")
    public void test_10_partitioningBy() {
        List<Person> people = getPeople();

        // TODO: 按年龄分为两组：30岁及以上 vs 30岁以下
        Map<Boolean, List<Person>> partitioned = null;

        // 验证代码
        assertThat(partitioned.get(true)).hasSize(3);   // Bob, David, Frank (>=30)
        assertThat(partitioned.get(false)).hasSize(3);  // Alice, Charlie, Eve (<30)
    }

    // ==================== 聚合操作 ====================

    @Test
    @DisplayName("5.11 summarizingInt - 统计汇总")
    public void test_11_summarizing() {
        List<Person> people = getPeople();

        // TODO: 获取年龄的统计信息（count, sum, min, average, max）
        IntSummaryStatistics stats = null;

        // 验证代码
        assertThat(stats.getCount()).isEqualTo(6);
        assertThat(stats.getMin()).isEqualTo(25);
        assertThat(stats.getMax()).isEqualTo(35);
    }

    @Test
    @DisplayName("5.12 maxBy/minBy - 最值")
    public void test_12_maxByMinBy() {
        List<Person> people = getPeople();

        // TODO: 找到年龄最大的人
        // 提示: Collectors.maxBy(Comparator)
        Optional<Person> oldest = null;

        // TODO: 找到年龄最小的人
        Optional<Person> youngest = null;

        // 验证代码
        assertThat(oldest).isPresent();
        assertThat(oldest.get().name()).isEqualTo("David");
        assertThat(youngest).isPresent();
        assertThat(youngest.get().age()).isEqualTo(25);
    }

    // ==================== 高级收集器 ====================

    @Test
    @DisplayName("5.13 collectingAndThen - 后处理")
    public void test_13_collectingAndThen() {
        List<String> words = Arrays.asList("apple", "banana", "cherry");

        // TODO: 收集为不可修改的List
        // 提示: collectingAndThen(toList(), Collections::unmodifiableList)
        List<String> unmodifiable = null;

        // 验证代码
        assertThat(unmodifiable).containsExactly("apple", "banana", "cherry");
        org.junit.jupiter.api.Assertions.assertThrows(
                UnsupportedOperationException.class,
                () -> unmodifiable.add("date")
        );
    }

    @Test
    @DisplayName("5.14 reducing - 自定义归约")
    public void test_14_reducing() {
        List<Person> people = getPeople();

        // TODO: 使用reducing收集器计算所有人的年龄之和
        // 提示: Collectors.reducing(identity, mapper, binaryOperator)
        Integer totalAge = null;

        // 验证代码
        assertThat(totalAge).isEqualTo(173); // 25+30+25+35+28+30
    }

    @Test
    @DisplayName("5.15 综合练习 - 复杂数据处理")
    public void test_15_comprehensive() {
        record Sale(String product, String region, double amount) {}

        List<Sale> sales = Arrays.asList(
                new Sale("Phone", "North", 1000),
                new Sale("Phone", "South", 1500),
                new Sale("Laptop", "North", 2000),
                new Sale("Laptop", "South", 2500),
                new Sale("Phone", "North", 800),
                new Sale("Tablet", "South", 600)
        );

        // TODO: 按地区分组，计算每个地区的总销售额
        Map<String, Double> salesByRegion = null;

        // TODO: 按产品分组，计算每个产品的平均销售额
        Map<String, Double> avgByProduct = null;

        // TODO: 按地区分组，收集每个地区销售的产品名称（去重）
        Map<String, Set<String>> productsByRegion = null;

        // 验证代码
        assertThat(salesByRegion.get("North")).isEqualTo(3800.0);  // 1000+2000+800
        assertThat(salesByRegion.get("South")).isEqualTo(4600.0);  // 1500+2500+600

        assertThat(avgByProduct.get("Phone")).isCloseTo(1100.0, org.assertj.core.data.Offset.offset(0.01));
        assertThat(avgByProduct.get("Laptop")).isEqualTo(2250.0);

        assertThat(productsByRegion.get("North")).containsExactlyInAnyOrder("Phone", "Laptop");
        assertThat(productsByRegion.get("South")).containsExactlyInAnyOrder("Phone", "Laptop", "Tablet");
    }
}
