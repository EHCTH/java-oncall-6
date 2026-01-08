package oncall.interfaces.adapter.inbound;

import oncall.application.port.inbound.OncallUseCase;
import oncall.domain.WorkDate;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class OutputView {
    private static final DateTimeFormatter EXCLUDE_LEGAL_HOLIDAY = DateTimeFormatter.ofPattern("M월 d일 EE");
    private static final DateTimeFormatter INCLUDE_LEGAL_HOLIDAY = DateTimeFormatter.ofPattern("M월 d일 EE(휴일)");


    public void display(List<OncallUseCase.ResponseWorker> responseWorkerList) {
        responseWorkerList
                .forEach(this::displayWorker);
    }
    private void displayWorker(OncallUseCase.ResponseWorker responseWorker) {
        WorkDate workDate = responseWorker.workDate();
        LocalDate today = workDate.getToday();
        if (workDate.isWeekDayAndLegalHoliday()) {
            System.out.printf("%s %s%n", today.format(INCLUDE_LEGAL_HOLIDAY), responseWorker.name());
            return;
        }
        System.out.printf("%s %s%n", today.format(EXCLUDE_LEGAL_HOLIDAY), responseWorker.name());
    }

}
