package software.ulpgc.kata1;

import java.time.LocalDate;
import java.time.Month;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Jose", LocalDate.of(1990, Month.AUGUST, 23));
        System.out.println(person);
    }
}
