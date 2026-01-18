package Consumer;

import java.util.Arrays;
import java.util.function.Consumer;

class ConsumerClass {
    public static void main(String[] args) {
        Consumer<Object> consumer = x -> {
            System.out.println(x);
        };
        consumer.accept(Arrays.asList(1,2,3,4,5));
    }
}
