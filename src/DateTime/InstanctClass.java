package DateTime;

import java.time.Instant;

public class InstanctClass {
    public static void main(String[] args) {
        long l = System.currentTimeMillis();  // milisecond
        System.out.println(l);

        Instant now = Instant.now();
        System.out.println(now);



    }
}
