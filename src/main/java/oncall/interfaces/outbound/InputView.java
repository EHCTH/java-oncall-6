package oncall.interfaces.outbound;

import camp.nextstep.edu.missionutils.Console;
import oncall.domain.Name;
import oncall.domain.WorkType;
import oncall.domain.Workers;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalAdjusters;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class InputView {
    private static final int YEAR = 2023;
    private static final DateTimeFormatter KOR_DAY_OF_WEEK =
            DateTimeFormatter.ofPattern("EE", Locale.KOREAN);
    public static final int MONTH_INDEX = 0;
    public static final int DAY_OF_WEEK_INDEX = 1;

    public LocalDate promptWorkDate() {
        System.out.println("날짜를 입력해주세요");
        String data = readLine();
//        String data = "5,월";

        List<String> list = splitByComma(data);

        int month = nextInt(list.get(MONTH_INDEX));
        validateMonthRange(month);
        DayOfWeek dayOfWeek = promptDayOfWeek(list.get(DAY_OF_WEEK_INDEX));

        return getFirstDayOfMonth(month, dayOfWeek);
    }

    private String readLine() {
        return Console.readLine();
    }

    private static List<String> splitByComma(String data) {
        return Arrays.stream(data.split(","))
                .toList();
    }

    private static LocalDate getFirstDayOfMonth(int month, DayOfWeek dayOfWeek) {
        LocalDate firstDayOfMonth = LocalDate.of(YEAR, month, 1);

        return firstDayOfMonth.with(TemporalAdjusters.firstInMonth(dayOfWeek));
    }

    public Workers promptWeekDayWorker() {
        System.out.println("평일 근무자 입력해주세요");
        String data = readLine();
//        String data = "준팍,도밥,고니,수아,루루,글로,솔로스타,우코,슬링키,참새,도리";
        return createWorkers(data, WorkType.WEEK_DAY);
    }

    public Workers promptWeekendWorker() {
        System.out.println("주말 근무자 입력해주세요");
        String data = readLine();
//        String data = "수아,루루,글로,솔로스타,우코,슬링키,참새,도리,준팍,도밥,고니";
        return createWorkers(data, WorkType.WEEKEND);
    }

    private static Workers createWorkers(String data, WorkType weekend) {
        return splitByComma(data)
                .stream()
                .map(Name::new)
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> new Workers(weekend, list)
                ));
    }

    private DayOfWeek promptDayOfWeek(String data) {
        try {
            TemporalAccessor parsed = KOR_DAY_OF_WEEK.parse(data);
            return DayOfWeek.from(parsed);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("[ERROR] 올바르지 않은 요일 형식입니다. 예) 월, 화, 수", e);
        }
    }

    private int nextInt(String data) {
        try {
            return Integer.parseInt(data);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해주세요", e);
        }
    }

    private void validateMonthRange(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("[ERROR] 1 ~ 12 숫자를 입력해주세요");
        }
    }
}
