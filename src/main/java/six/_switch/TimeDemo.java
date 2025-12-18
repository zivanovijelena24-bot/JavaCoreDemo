package six._switch;

import java.time.LocalDate;
import java.time.Period;

public class TimeDemo {
    static void main(String[] args) {
     LocalDate today = LocalDate.now();
     LocalDate birthday = LocalDate.of(1998, 9, 12);
        Period period = birthday.until(today);
        System.out.println(period.getYears());

    }
}
