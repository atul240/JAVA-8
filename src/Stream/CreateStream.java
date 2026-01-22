package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreateStream {
    public static void main(String[] args) {

//        from collections
        List<String> list = Arrays.asList("Apple", "Banana", "Cat", "Dog");
        Stream<String> stream = list.stream();

//        from array
        String[] arr = {"Apple", "Banana", "Cat", "Dog"};
        Stream<String> stream1 = Arrays.stream(arr);

//        direct
        Stream<Integer> integerStream = Stream.of(1,2,3);

//        range
        Stream<Integer> limit = Stream.iterate(0, n -> n + 1).limit(100);

        Stream<Integer> limit1 = Stream.generate(() -> (int) Math.random() * 100).limit(5);
    }
}
