package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 12, 34, 45, 56, 6, 778, 89, 90, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0);
        List<Integer> collect = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(collect);
        List<Integer> collect1 = collect.stream().map(x -> x * 2).collect(Collectors.toList());
        System.out.println(collect1);

        List<Integer> collect2 = list.stream().filter(n -> n % 2 == 0).map(x -> x * 2).collect(Collectors.toList());
        System.out.println(collect2);

        List<Integer> collect3 = list.stream().filter(n -> n % 2 == 0).distinct().map(x -> x * 2).collect(Collectors.toList());
        System.out.println(collect3);

        List<Integer> collect4 = list.stream().filter(n -> n % 2 == 0).distinct().sorted((a, b) -> b - a).map(x -> x * 2).collect(Collectors.toList());
        System.out.println(collect4);

        List<Integer> collect5 = list.stream().filter(n -> n % 2 == 0).distinct().sorted((a, b) -> b - a).skip(2).limit(4).map(x -> x * 2).collect(Collectors.toList());
        System.out.println(collect5);

        List<Integer> collect6 = Stream.iterate(0, n -> n + 1).limit(101).skip(1).filter(x -> x % 2 == 0).collect(Collectors.toList());
        System.out.println(collect6);

        List<Integer> collect7 = Stream.iterate(0, n -> n + 1).limit(101).skip(1).filter(x -> x % 2 == 0).collect(Collectors.toList());
        System.out.println(collect7);

//        1 to 1000 number sum
        int sum = Stream.iterate(0, n -> n + 1).limit(101).skip(1).filter(n -> n % 2 == 0).peek(x -> System.out.println(x)).mapToInt(Integer::intValue).sum();
        System.out.println(sum);

    }
}
