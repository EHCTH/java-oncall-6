package oncall.domain;

import javax.swing.*;
import java.time.LocalDate;
import java.util.Arrays;

public enum SpecialDay {
    신정(1, 1),
    삼일절(3, 1),
    어린이날(5, 5),
    현충일(6, 6),
    광복절(8, 15),
    개천절(10, 3),
    한글날(10, 9),
    크리스마스(12, 25);
    private final LocalDate localDate;

    SpecialDay(int month, int day) {
        this.localDate = LocalDate.of(2023, month, day);
    }

    public static boolean contains(LocalDate localDate) {
        return Arrays.stream(values()).anyMatch(x -> x.localDate.equals(localDate));
    }
}
