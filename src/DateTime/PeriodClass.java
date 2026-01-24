package DateTime;

import java.time.LocalDate;
import java.time.Period;

public class PeriodClass {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
        LocalDate then = LocalDate.of(1912, 2, 1);
        Period between = Period.between(now, then);
        System.out.println(between);

        /*
        * jb bada time diffrence nikalna ho to use store karne ke liye Period class ka use hota h.
        * */

    }
}
