package oncall.domain;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

public class WorkDate {
    private final LocalDate today;

    public WorkDate(LocalDate today) {
        this.today = today;
    }

    public LocalDate getToday() {
        return today;
    }

    public List<WorkDate> dates() {
        LocalDate end = today.with(TemporalAdjusters.lastDayOfMonth());
        return today.datesUntil(end.plusDays(1))
                .map(WorkDate::new)
                .toList();
    }

    public boolean isWeekendOrLegalHoliday() {
        if (LegalHoliday.contains(today)) {
            return true;
        }
        return isWeekend();
    }

    public boolean isWeekDayAndLegalHoliday() {
        return isWeekday() && LegalHoliday.contains(today);
    }

    private boolean isWeekend() {
        DayOfWeek dayOfWeek = today.getDayOfWeek();
        return dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
    }

    private boolean isWeekday() {
        return !isWeekend();
    }
}
