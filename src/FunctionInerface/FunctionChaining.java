package FunctionInerface;

import java.util.function.Function;

public class FunctionChaining {
    public static void main(String[] args) {
        Function<Integer, Integer> valueDouble = x -> x * 2;
        Function<Integer, Integer> valueQube = x -> x * x * x;

        System.out.println(valueDouble.andThen(valueQube).apply(2));
        System.out.println(valueQube.andThen(valueDouble).apply(2));

        System.out.println(valueDouble.compose(valueQube).apply(2));

    }
}
