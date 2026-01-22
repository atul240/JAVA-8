package Stream;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int sum = Arrays.stream(arr).filter(x -> x%2 == 0).sum();
        System.out.println("sum :: "+sum);
    }
}
