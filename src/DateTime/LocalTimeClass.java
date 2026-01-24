package DateTime;

import java.time.LocalTime;

public class LocalTimeClass {
    public static void main(String[] args) {
        LocalTime now = LocalTime.now();
        LocalTime customTime = LocalTime.of ( 14,  30);
        LocalTime parsedTime = LocalTime.parse("15:30:45");
        LocalTime BeforeOneHour = now.minusHours ( 1);
        if (now.isAfter (BeforeOneHour)) {
            System.out.println("Han bhai");
        }
    }
}
