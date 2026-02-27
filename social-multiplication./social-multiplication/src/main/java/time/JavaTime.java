package time;

import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Timer;

public class JavaTime {

    public static void main(String[] args) {
        LocalDate date = LocalDate.of(1995,11,17);
        System.out.println(date.getYear());
        System.out.println(date.getMonth());
        System.out.println(date.getDayOfMonth());
        System.out.println(date.getDayOfWeek());
        var k=   date.withMonth(12);
        System.out.println(k);

        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("dd-MMMM-yyyy", Locale.CANADA_FRENCH);
       var dd= date.format(dateTimeFormatter);
        System.out.println(dd);
    }


}
