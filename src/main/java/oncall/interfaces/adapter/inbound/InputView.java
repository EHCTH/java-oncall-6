package oncall.interfaces.adapter.inbound;

import camp.nextstep.edu.missionutils.Console;
import oncall.domain.WorkDate;
import oncall.domain.WorkType;
import oncall.domain.Worker;
import oncall.domain.Workers;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalAdjusters;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    private static final DateTimeFormatter KOR_DAY_OF_WEEK_FORMATTER = DateTimeFormatter.ofPattern("EE");
    public static final String DISPLAY_DATE = "비상 근무를 배정할 월과 시작 요일을 입력하세요>";
    public static final String DISPLAY_WEEKDAY_WORKER = "평일 비상 근무 순번대로 사원 닉네임을 입력하세요>";
    public static final String DISPLAY_WEEKEND_WORKER = "휴일 비상 근무 순번대로 사원 닉네임을 입력하세요>";
    public WorkDate promptWorkDate() {
        System.out.println(DISPLAY_DATE);
        List<String> parse = Arrays.stream(readLine().split(","))
                .map(String::trim)
                .toList();
        int month = parseInt(parse.get(0));
        LocalDate localDate = parseDate(month, parse.get(1));
        return new WorkDate(localDate);
    }

    public Workers promptWeekDayWorkers() {
        System.out.println(DISPLAY_WEEKDAY_WORKER);
        return Arrays.stream(readLine().split(","))
                .map(String::trim)
                .map(Worker::new)
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        workers -> new Workers(WorkType.WORK_DATE, workers)
                ));
    }
    public Workers promptWeekendWorkers() {
        System.out.println(DISPLAY_WEEKEND_WORKER);
        return Arrays.stream(readLine().split(","))
                .map(String::trim)
                .map(Worker::new)
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        workers -> new Workers(WorkType.HOLI_DAY, workers)
                ));
    }

    private String readLine() {
        return Console.readLine();
    }

    private int parseInt(String data) {
        try {
            return Integer.parseInt(data);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 정수를 입력해주세요");
        }
    }

    private LocalDate parseDate(int month, String dayOfWeekData) {
        try {
            LocalDate localDate = LocalDate.of(2023, month, 1);
            TemporalAccessor parse = KOR_DAY_OF_WEEK_FORMATTER.parse(dayOfWeekData);
            DayOfWeek dayOfWeek = DayOfWeek.from(parse);
            return localDate.with(TemporalAdjusters.firstInMonth(dayOfWeek));

        } catch (DateTimeException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 날짜 형식으로 입력해주세요");
        }
    }

    private LocalTime parseTime(String data) {
        try {
            return LocalTime.parse(data);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 시간 형식으로 입력해주세요");
        }
    }

    private LocalDateTime parseDateTime(String data) {
        try {
            return LocalDateTime.parse(data);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 날짜 형식으로 입력해주세요");
        }
    }

}
