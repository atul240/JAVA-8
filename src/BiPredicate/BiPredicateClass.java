package BiPredicate;

import java.util.function.BiPredicate;

public class BiPredicateClass {
    public static void main(String[] args) {
        BiPredicate<Integer, Integer> biPredicate = (x, y) -> x > y;
        System.out.println(biPredicate.test(4,2));
    }
}
