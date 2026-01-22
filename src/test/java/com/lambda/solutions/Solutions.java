package com.lambda.solutions;

/**
 * 参考答案
 *
 * 这个文件包含所有练习的参考答案。
 * 建议先自己尝试完成练习，遇到困难时再参考。
 *
 * 答案按练习编号组织，方便查找。
 */
public class Solutions {

    /*
     * ==================== Exercise 01: Lambda基础语法 ====================
     *
     * 1.1 无参数Lambda
     * Runnable runnable = () -> flag[0] = true;
     *
     * 1.2 单参数Lambda
     * Function<String, String> toUpperCase = s -> s.toUpperCase();
     *
     * 1.3 双参数Lambda
     * BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
     *
     * 1.4 Comparator Lambda
     * Comparator<String> byLength = (s1, s2) -> s1.length() - s2.length();
     * // 或: Comparator.comparingInt(String::length)
     *
     * 1.5 多行Lambda
     * Function<String, Integer> countVowels = s -> {
     *     int count = 0;
     *     for (char c : s.toLowerCase().toCharArray()) {
     *         if ("aeiou".indexOf(c) >= 0) count++;
     *     }
     *     return count;
     * };
     *
     * 1.6 捕获外部变量
     * Function<String, String> greeter = name -> prefix + name;
     *
     * 1.7 替换匿名内部类
     * BinaryOperator<Integer> multiply = (a, b) -> a * b;
     *
     * 1.8 类型推断
     * Comparator<Integer> descending = (a, b) -> b - a;
     * // 或: Comparator.reverseOrder()
     */

    /*
     * ==================== Exercise 02: 函数式接口 ====================
     *
     * 2.1 Predicate判空
     * Predicate<String> isNullOrEmpty = s -> s == null || s.isEmpty();
     *
     * 2.2 Predicate组合
     * Predicate<Integer> isPositiveAndEven = isPositive.and(isEven);
     * Predicate<Integer> isPositiveOrEven = isPositive.or(isEven);
     * Predicate<Integer> isNotPositive = isPositive.negate();
     *
     * 2.3 Function基础
     * Function<String, Integer> stringLength = s -> s.length();
     * // 或: String::length
     *
     * 2.4 Function链式调用
     * Function<String, Integer> lengthThenDouble = stringLength.andThen(doubleIt);
     * Function<Integer, Integer> doubleThenDouble = doubleIt.andThen(doubleIt);
     *
     * 2.5 Consumer基础
     * Consumer<String> addToList = s -> results.add(s);
     * // 或: results::add
     *
     * 2.6 Consumer链式调用
     * Consumer<String> logBoth = logStart.andThen(logEnd);
     *
     * 2.7 Supplier基础
     * Supplier<String> defaultMessage = () -> "N/A";
     * Supplier<List<Integer>> emptyList = () -> new ArrayList<>();
     * // 或: ArrayList::new
     *
     * 2.8 UnaryOperator
     * UnaryOperator<String> addExclamation = s -> s + "!";
     * UnaryOperator<Integer> square = n -> n * n;
     *
     * 2.9 BinaryOperator
     * BinaryOperator<Integer> max = (a, b) -> a > b ? a : b;
     * // 或: Math::max 或 Integer::max
     * BinaryOperator<String> concat = (a, b) -> a + b;
     *
     * 2.10 BiFunction
     * BiFunction<String, String, String> fullName = (first, last) -> first + " " + last;
     *
     * 2.11 BiPredicate
     * BiPredicate<String, String> startsWith = (s, prefix) -> s.startsWith(prefix);
     * // 或: String::startsWith
     *
     * 2.12 原始类型特化
     * IntPredicate isOdd = n -> n % 2 != 0;
     * IntFunction<String> intToString = n -> String.valueOf(n);
     * // 或: String::valueOf
     * IntUnaryOperator triple = n -> n * 3;
     * IntBinaryOperator subtract = (a, b) -> a - b;
     */

    /*
     * ==================== Exercise 03: Stream流基础 ====================
     *
     * 3.1 从集合创建Stream
     * List<String> result = list.stream().collect(Collectors.toList());
     * // 或: list.stream().toList() (Java 16+)
     *
     * 3.2 Stream.of
     * List<Integer> result = Stream.of(1, 2, 3).collect(Collectors.toList());
     *
     * 3.3 Stream.generate
     * List<String> result = Stream.generate(() -> "hello")
     *                             .limit(5)
     *                             .collect(Collectors.toList());
     *
     * 3.4 Stream.iterate
     * List<Integer> result = Stream.iterate(0, n -> n + 2)
     *                              .limit(5)
     *                              .collect(Collectors.toList());
     *
     * 3.5 IntStream.range
     * List<Integer> result = IntStream.rangeClosed(1, 5)
     *                                 .boxed()
     *                                 .collect(Collectors.toList());
     *
     * 3.6 filter
     * List<Integer> evens = numbers.stream()
     *                              .filter(n -> n % 2 == 0)
     *                              .collect(Collectors.toList());
     *
     * 3.7 map
     * List<String> upperCased = words.stream()
     *                                .map(String::toUpperCase)
     *                                .collect(Collectors.toList());
     *
     * 3.8 mapToInt
     * int totalLength = words.stream().mapToInt(String::length).sum();
     *
     * 3.9 distinct
     * List<Integer> unique = numbers.stream().distinct().collect(Collectors.toList());
     *
     * 3.10 sorted
     * List<Integer> ascending = numbers.stream().sorted().collect(Collectors.toList());
     * List<Integer> descending = numbers.stream()
     *                                   .sorted(Comparator.reverseOrder())
     *                                   .collect(Collectors.toList());
     *
     * 3.11 limit和skip
     * List<Integer> firstFive = numbers.stream().limit(5).collect(Collectors.toList());
     * List<Integer> skipThree = numbers.stream().skip(3).collect(Collectors.toList());
     * List<Integer> page = numbers.stream().skip(2).limit(3).collect(Collectors.toList());
     *
     * 3.12 forEach
     * numbers.stream().forEach(n -> results.add(n * 2));
     *
     * 3.13 count
     * long count = words.stream().filter(w -> w.startsWith("a")).count();
     *
     * 3.14 匹配判断
     * boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);
     * boolean anyGreaterThan5 = numbers.stream().anyMatch(n -> n > 5);
     * boolean noNegative = numbers.stream().noneMatch(n -> n < 0);
     *
     * 3.15 查找
     * String firstWithB = words.stream()
     *                          .filter(w -> w.startsWith("b"))
     *                          .findFirst()
     *                          .orElse("");
     * String firstWithX = words.stream()
     *                          .filter(w -> w.startsWith("x"))
     *                          .findFirst()
     *                          .orElse("not found");
     *
     * 3.16 reduce
     * int product = numbers.stream().reduce(1, (a, b) -> a * b);
     * int max = numbers.stream().reduce((a, b) -> a > b ? a : b).orElse(0);
     *
     * 3.17 toArray
     * String[] array = list.stream().toArray(String[]::new);
     */

    /*
     * ==================== Exercise 04: Stream中间操作进阶 ====================
     *
     * 4.1 flatMap展平
     * List<Integer> flattened = nested.stream()
     *                                 .flatMap(List::stream)
     *                                 .collect(Collectors.toList());
     *
     * 4.2 flatMap字符
     * List<Character> uniqueChars = words.stream()
     *     .flatMap(word -> word.chars().mapToObj(c -> (char) c))
     *     .map(Character::toLowerCase)
     *     .distinct()
     *     .sorted()
     *     .collect(Collectors.toList());
     *
     * 4.3 flatMap Optional
     * List<String> values = optionals.stream()
     *                                .flatMap(Optional::stream)
     *                                .collect(Collectors.toList());
     *
     * 4.4 flatMap一对多
     * List<String> allPhones = people.stream()
     *                                .flatMap(p -> p.phones().stream())
     *                                .collect(Collectors.toList());
     *
     * 4.5 多条件排序
     * List<String> sortedNames = employees.stream()
     *     .sorted(Comparator.comparing(Employee::department)
     *                       .thenComparing(Employee::salary, Comparator.reverseOrder()))
     *     .map(Employee::name)
     *     .collect(Collectors.toList());
     *
     * 4.6 处理null
     * List<String> sorted = words.stream()
     *     .sorted(Comparator.nullsLast(Comparator.naturalOrder()))
     *     .collect(Collectors.toList());
     *
     * 4.7 peek
     * List<Integer> result = numbers.stream()
     *     .filter(n -> n % 2 == 0)
     *     .peek(n -> log.add("filter: " + n))
     *     .map(n -> n * 2)
     *     .peek(n -> log.add("map: " + n))
     *     .collect(Collectors.toList());
     *
     * 4.8 takeWhile
     * List<Integer> evensPrefix = numbers.stream()
     *     .takeWhile(n -> n % 2 == 0)
     *     .collect(Collectors.toList());
     *
     * 4.9 dropWhile
     * List<Integer> afterOdd = numbers.stream()
     *     .dropWhile(n -> n % 2 == 0)
     *     .collect(Collectors.toList());
     *
     * 4.10 数据处理管道
     * String topProduct = orders.stream()
     *     .collect(Collectors.groupingBy(
     *         Order::product,
     *         Collectors.summingDouble(o -> o.quantity() * o.price())))
     *     .entrySet().stream()
     *     .max(Map.Entry.comparingByValue())
     *     .map(Map.Entry::getKey)
     *     .orElse("");
     *
     * 4.11 flatMapToInt
     * double avgLength = sentences.stream()
     *     .flatMap(s -> Arrays.stream(s.split(" ")))
     *     .mapToInt(String::length)
     *     .average()
     *     .orElse(0.0);
     */

    /*
     * ==================== Exercise 05: Collectors收集器 ====================
     *
     * 5.1 toList/toSet
     * List<Integer> list = numbers.stream().collect(Collectors.toList());
     * Set<Integer> set = numbers.stream().collect(Collectors.toSet());
     *
     * 5.2 toMap
     * Map<String, Integer> nameToAge = people.stream()
     *     .collect(Collectors.toMap(Person::name, Person::age));
     *
     * 5.3 toMap处理冲突
     * Map<String, Integer> cityCount = people.stream()
     *     .collect(Collectors.toMap(
     *         Person::city,
     *         p -> 1,
     *         Integer::sum));
     *
     * 5.4 joining
     * String joined = words.stream().collect(Collectors.joining(","));
     * String formatted = words.stream().collect(Collectors.joining(" | ", "[", "]"));
     *
     * 5.5 groupingBy简单分组
     * Map<String, List<Person>> byCity = people.stream()
     *     .collect(Collectors.groupingBy(Person::city));
     *
     * 5.6 groupingBy计数
     * Map<String, Long> countByCity = people.stream()
     *     .collect(Collectors.groupingBy(Person::city, Collectors.counting()));
     *
     * 5.7 groupingBy平均值
     * Map<String, Double> avgAgeByCity = people.stream()
     *     .collect(Collectors.groupingBy(
     *         Person::city,
     *         Collectors.averagingInt(Person::age)));
     *
     * 5.8 groupingBy mapping
     * Map<String, List<String>> namesByCity = people.stream()
     *     .collect(Collectors.groupingBy(
     *         Person::city,
     *         Collectors.mapping(Person::name, Collectors.toList())));
     *
     * 5.9 多级分组
     * Map<String, Map<Integer, List<Person>>> byCityThenAge = people.stream()
     *     .collect(Collectors.groupingBy(
     *         Person::city,
     *         Collectors.groupingBy(Person::age)));
     *
     * 5.10 partitioningBy
     * Map<Boolean, List<Person>> partitioned = people.stream()
     *     .collect(Collectors.partitioningBy(p -> p.age() >= 30));
     *
     * 5.11 summarizingInt
     * IntSummaryStatistics stats = people.stream()
     *     .collect(Collectors.summarizingInt(Person::age));
     *
     * 5.12 maxBy/minBy
     * Optional<Person> oldest = people.stream()
     *     .collect(Collectors.maxBy(Comparator.comparingInt(Person::age)));
     * Optional<Person> youngest = people.stream()
     *     .collect(Collectors.minBy(Comparator.comparingInt(Person::age)));
     *
     * 5.13 collectingAndThen
     * List<String> unmodifiable = words.stream()
     *     .collect(Collectors.collectingAndThen(
     *         Collectors.toList(),
     *         Collections::unmodifiableList));
     *
     * 5.14 reducing
     * Integer totalAge = people.stream()
     *     .collect(Collectors.reducing(0, Person::age, Integer::sum));
     *
     * 5.15 综合练习
     * Map<String, Double> salesByRegion = sales.stream()
     *     .collect(Collectors.groupingBy(
     *         Sale::region,
     *         Collectors.summingDouble(Sale::amount)));
     *
     * Map<String, Double> avgByProduct = sales.stream()
     *     .collect(Collectors.groupingBy(
     *         Sale::product,
     *         Collectors.averagingDouble(Sale::amount)));
     *
     * Map<String, Set<String>> productsByRegion = sales.stream()
     *     .collect(Collectors.groupingBy(
     *         Sale::region,
     *         Collectors.mapping(Sale::product, Collectors.toSet())));
     */

    /*
     * ==================== Exercise 06: 方法引用 ====================
     *
     * 6.1 静态方法引用
     * List<Integer> ints = numbers.stream().map(Integer::parseInt).collect(Collectors.toList());
     *
     * 6.2 Math静态方法
     * List<Integer> absolutes = numbers.stream().map(Math::abs).collect(Collectors.toList());
     *
     * 6.3 自定义静态方法
     * List<String> reversed = words.stream()
     *     .map(Exercise06_MethodReference::reverse)
     *     .collect(Collectors.toList());
     *
     * 6.4 特定实例方法引用
     * List<String> greetings = names.stream().map(prefix::concat).collect(Collectors.toList());
     *
     * 6.5 集合方法引用
     * List<String> valid = names.stream().filter(validNames::contains).collect(Collectors.toList());
     *
     * 6.6 String::toUpperCase
     * List<String> upper = words.stream().map(String::toUpperCase).collect(Collectors.toList());
     *
     * 6.7 String::length
     * List<Integer> lengths = words.stream().map(String::length).collect(Collectors.toList());
     *
     * 6.8 compareToIgnoreCase
     * List<String> sorted = words.stream()
     *     .sorted(String::compareToIgnoreCase)
     *     .collect(Collectors.toList());
     *
     * 6.9 无参构造方法引用
     * Supplier<List<String>> listFactory = ArrayList::new;
     *
     * 6.10 有参构造方法引用
     * List<Greeting> greetings = names.stream().map(Greeting::new).collect(Collectors.toList());
     *
     * 6.11 数组构造方法引用
     * String[] array = words.stream().toArray(String[]::new);
     *
     * 6.12 综合练习
     * List<String> names = people.stream().map(Person::name).collect(Collectors.toList());
     * List<Person> sortedByAge = people.stream()
     *     .sorted(Comparator.comparing(Person::age))
     *     .collect(Collectors.toList());
     * String allNames = people.stream().map(Person::name).collect(Collectors.joining(", "));
     *
     * 6.13 方法引用vs Lambda
     * List<String> strings = numbers.stream().map(String::valueOf).collect(Collectors.toList());
     * List<String> doubled = numbers.stream()
     *     .map(n -> String.valueOf(n * 2))
     *     .collect(Collectors.toList());
     */

    /*
     * ==================== Exercise 07: Optional类 ====================
     *
     * 7.1 创建Optional
     * Optional<String> present = Optional.of("hello");
     * Optional<String> empty = Optional.empty();
     * Optional<String> maybeEmpty = Optional.ofNullable(nullValue);
     *
     * 7.2 orElse
     * String value1 = present.orElse("default");
     * String value2 = empty.orElse("default");
     *
     * 7.3 orElseGet
     * String value = empty.orElseGet(() -> {
     *     callCount[0]++;
     *     return expensiveDefault;
     * });
     *
     * 7.4 orElseThrow
     * empty.orElseThrow(() -> new IllegalStateException("Value is required"));
     *
     * 7.5 map链式转换
     * Optional<Integer> length = name.map(String::trim)
     *                                .map(String::toUpperCase)
     *                                .map(String::length);
     *
     * 7.6 flatMap
     * Optional<String> city1 = Optional.of(personWithAddress)
     *     .flatMap(Person::address)
     *     .map(Address::city);
     *
     * 7.7 filter
     * Optional<Integer> evenOnly = number.filter(n -> n % 2 == 0);
     * Optional<Integer> greaterThan100 = number.filter(n -> n > 100);
     *
     * 7.8 ifPresent
     * name.ifPresent(results::add);
     *
     * 7.9 ifPresentOrElse
     * present.ifPresentOrElse(results::add, () -> results.add("EMPTY"));
     * empty.ifPresentOrElse(results::add, () -> results.add("EMPTY"));
     *
     * 7.10 or
     * Optional<String> result = empty.or(() -> backup);
     *
     * 7.11 Optional.stream
     * List<String> values = optionals.stream()
     *     .flatMap(Optional::stream)
     *     .collect(Collectors.toList());
     *
     * 7.12 Stream中使用Optional
     * List<String> emails = users.stream()
     *     .map(u -> Optional.ofNullable(u.email()))
     *     .flatMap(Optional::stream)
     *     .collect(Collectors.toList());
     *
     * 7.13 避免反模式
     * String result = name.map(String::toUpperCase).orElse("UNKNOWN");
     *
     * 7.14 综合练习
     * String dept1 = Optional.ofNullable(companyWithCeo.ceo())
     *     .map(Employee::department)
     *     .map(Department::name)
     *     .orElse("N/A");
     *
     * 7.15 原始类型Optional
     * OptionalInt optInt = OptionalInt.of(42);
     * OptionalDouble optDouble = OptionalDouble.empty();
     */

    /*
     * ==================== Exercise 08: 并行流 ====================
     *
     * 8.1 创建并行流
     * Stream<Integer> parallelStream1 = numbers.parallelStream();
     * Stream<Integer> parallelStream2 = numbers.stream().parallel();
     *
     * 8.2 转换
     * List<Integer> result = numbers.parallelStream()
     *     .sequential()
     *     .collect(Collectors.toList());
     *
     * 8.3 并行求和
     * long sum = numbers.parallelStream().mapToLong(Integer::longValue).sum();
     *
     * 8.4 并行归约
     * long factorial = numbers.parallelStream()
     *     .reduce(1L, (a, b) -> a * b, (a, b) -> a * b);
     *
     * 8.5 线程安全集合
     * Set<Integer> evens = numbers.parallelStream()
     *     .filter(n -> n % 2 == 0)
     *     .collect(Collectors.toSet());
     *
     * 8.6 原子变量
     * numbers.parallelStream()
     *     .filter(n -> n % 2 == 0)
     *     .forEach(n -> counter.incrementAndGet());
     *
     * 8.7 避免共享可变状态
     * List<Integer> correctResults = numbers.parallelStream().collect(Collectors.toList());
     *
     * 8.8 forEachOrdered
     * numbers.parallelStream().forEachOrdered(results::add);
     *
     * 8.9 数据源性能
     * long sumFromArrayList = arrayList.parallelStream().mapToLong(Integer::longValue).sum();
     *
     * 8.10 findAny vs findFirst
     * Optional<Integer> first = numbers.parallelStream()
     *     .filter(n -> n > 50 && n % 2 == 0)
     *     .findFirst();
     *
     * 8.11 并行处理
     * List<String> processed = data.parallelStream()
     *     .filter(s -> s.contains("999"))
     *     .map(String::toUpperCase)
     *     .collect(Collectors.toList());
     *
     * 8.12 并行分组
     * Map<Boolean, List<Integer>> grouped = numbers.parallelStream()
     *     .collect(Collectors.groupingByConcurrent(n -> n % 2 != 0));
     *
     * 8.13 综合练习
     * double totalPurchase = transactions.parallelStream()
     *     .filter(t -> "PURCHASE".equals(t.type()))
     *     .mapToDouble(Transaction::amount)
     *     .sum();
     * Map<String, Long> countByType = transactions.parallelStream()
     *     .collect(Collectors.groupingByConcurrent(Transaction::type, Collectors.counting()));
     */

    /*
     * ==================== Exercise 09: 高级主题 ====================
     *
     * 9.1 自定义函数式接口
     * TriFunction<Integer, Integer, Integer, Integer> sum3 = (a, b, c) -> a + b + c;
     * TriFunction<String, String, String, String> concat3 = (a, b, c) -> a + b + c;
     *
     * 9.2 处理受检异常
     * private <T, R> Function<T, R> wrapException(ThrowingFunction<T, R, Exception> throwing) {
     *     return t -> {
     *         try {
     *             return throwing.apply(t);
     *         } catch (Exception e) {
     *             throw new RuntimeException(e);
     *         }
     *     };
     * }
     *
     * 9.3 闭包
     * Function<Integer, Integer> multiplyBy3 = n -> n * multiplier;
     *
     * 9.4 闭包工厂
     * private Function<Integer, Integer> createAdder(int valueToAdd) {
     *     return n -> n + valueToAdd;
     * }
     *
     * 9.5 柯里化
     * Function<Integer, Function<Integer, Integer>> curriedAdd = a -> b -> a + b;
     *
     * 9.6 部分应用
     * private <T, U, R> Function<U, R> partial(BiFunction<T, U, R> biFunc, T firstArg) {
     *     return u -> biFunc.apply(firstArg, u);
     * }
     *
     * 9.7 惰性求值
     * public T get() {
     *     if (!computed) {
     *         value = supplier.get();
     *         computed = true;
     *     }
     *     return value;
     * }
     *
     * 9.8 函数组合
     * Function<Integer, Integer> multiplyThenAdd = multiplyBy2.andThen(add10);
     * Function<Integer, Integer> addThenMultiply = add10.andThen(multiplyBy2);
     *
     * 9.9 Predicate组合
     * Predicate<String> combined = isNotEmpty.and(isShort).and(startsWithA);
     *
     * 9.10 memoization
     * private <T, R> Function<T, R> memoize(Function<T, R> function) {
     *     Map<T, R> cache = new HashMap<>();
     *     return t -> cache.computeIfAbsent(t, function);
     * }
     *
     * 9.12 策略模式
     * Function<Order, Double> noDiscount = order -> order.amount();
     * Function<Order, Double> tenPercentOff = order -> order.amount() * 0.9;
     * Function<Order, Double> twentyPercentOff = order -> order.amount() * 0.8;
     */
}
