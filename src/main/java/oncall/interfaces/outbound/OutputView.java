package oncall.interfaces.outbound;

import oncall.application.inbound.OncallUseCase;
import oncall.domain.Name;
import oncall.domain.WorkDate;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class OutputView {
    private final DateTimeFormatter output = DateTimeFormatter.ofPattern("M월 d일 EE", Locale.KOREA);
    private final DateTimeFormatter outputSpecialDay = DateTimeFormatter.ofPattern("M월 d일 EE(휴일)", Locale.KOREA);
    public void display(List<OncallUseCase.Response> responseList) {
        responseList.forEach(this::display);
    }
    private void display(OncallUseCase.Response response) {
        WorkDate workDate = response.workDate();
        Name name = response.name();
        System.out.printf("%s %s%n", convertDisplay(workDate), name.getName());
    }
    private String convertDisplay(WorkDate workDate) {
        if (workDate.isSpecialDay() && workDate.isWeekDay()) {
            return workDate.getLocalDate().format(outputSpecialDay);
        }
        return workDate.getLocalDate().format(output);
    }
}
