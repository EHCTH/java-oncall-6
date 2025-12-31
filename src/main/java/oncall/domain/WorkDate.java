package oncall.domain;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class WorkDate {
    private final LocalDate localDate;

    public WorkDate(LocalDate localDate) {
        this.localDate = localDate;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public List<WorkDate> dates() {
        LocalDate lastDate = getLastDate();
        return localDate.datesUntil(lastDate.plusDays(1))
                .map(WorkDate::new)
                .toList();

    }

    public WorkType computeWorkType() {
        if (isWeekend() || isSpecialDay()) {
            return WorkType.WEEKEND;
        }
        return WorkType.WEEK_DAY;
    }
    public boolean isWeekDay() {
        return !isWeekend();
    }

    private boolean isWeekend() {
        DayOfWeek dayOfWeek = localDate.getDayOfWeek();
        return dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
    }

    public boolean isSpecialDay() {
        return SpecialDay.contains(localDate);
    }

    private LocalDate getLastDate() {
        return localDate.with(TemporalAdjusters.lastDayOfMonth());
    }
}
