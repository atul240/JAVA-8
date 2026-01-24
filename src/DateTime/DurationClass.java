package DateTime;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class DurationClass {
    public static void main(String[] args) throws InterruptedException {
        Instant start = Instant.now();
        Integer sum = 0;
        for(Integer i=0; i<Integer.MAX_VALUE; i++){
            sum += i;
        }
        System.out.println("sum :: "+sum);
        Instant end = Instant.now();
        Duration d1 = Duration.between(start, end);
        Duration d2 = Duration.of(1, ChronoUnit.MILLIS);

        System.out.println(start);
        System.out.println(end);
        System.out.println(d1);
        System.out.println(d2);

        /*
        * jb milisecond, second, minute, hour pr operations perform karna ho to Duration Use hota h
        * */

//        sum :: 1073741825

    }
}
