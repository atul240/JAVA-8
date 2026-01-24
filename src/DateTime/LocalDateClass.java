package DateTime;

import java.time.LocalDate;
import java.time.Month;
import java.util.function.Predicate;

public class LocalDateClass {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
        LocalDate customDate = LocalDate.of(1990, 2, 2);
        System.out.println(customDate);


        int dayOfMonth = now.getDayOfMonth();
        Month month = now.getMonth();
        System.out.println(month);

        int year = now.getYear();
        System.out.println(year);

        LocalDate today = LocalDate.now();
        System.out.println(today);

        LocalDate yesterday = today.minusDays(1);
        System.out.println(yesterday);

        Predicate<LocalDate> isRight = date -> date.isAfter(yesterday);

        System.out.println(isRight.test(today));
        System.out.println(isRight.test(yesterday));


    }
}
