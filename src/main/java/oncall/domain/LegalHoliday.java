package oncall.domain;

import java.time.LocalDate;
import java.util.Arrays;

public enum LegalHoliday {
    신정(1,1),
    삼일절(3, 1),
    어린이날(5, 5),
    현충일(6, 6),
    광복절(8, 15),
    개천절(10, 3),
    한글날(10, 9),
    성탄절(12, 25);
    private final LocalDate date;

    LegalHoliday(int month, int day) {
        this.date = LocalDate.of(2027, month, day);
    }

    public static boolean contains(LocalDate date) {
        return Arrays.stream(values())
                .anyMatch(x -> x.date.equals(date));

    }
}
