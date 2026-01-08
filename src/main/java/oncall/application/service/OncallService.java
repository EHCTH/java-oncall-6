package oncall.application.service;

import oncall.application.port.inbound.OncallUseCase;
import oncall.domain.WorkDate;
import oncall.domain.Worker;
import oncall.domain.Workers;

import java.util.List;

public class OncallService implements OncallUseCase {
    @Override

    public List<ResponseWorker> process(WorkDate workDate, Workers weekday, Workers holiday) {
        return workDate.dates()
                .stream()
                .map(x -> getResponseWorkers(x, weekday, holiday))
                .toList();
    }

    private ResponseWorker getResponseWorkers(WorkDate workDate, Workers weekDayWorker, Workers holidayWorker) {
        if (workDate.isWeekendOrLegalHoliday()) {
            return createResponseWorker(holidayWorker.computeWork(weekDayWorker), workDate);
        }
        return createResponseWorker(weekDayWorker.computeWork(holidayWorker), workDate);
    }

    private ResponseWorker createResponseWorker(Worker worker, WorkDate workDate) {
        return new ResponseWorker(worker.getName(), workDate);
    }

}
