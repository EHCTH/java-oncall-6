package oncall.application.port.inbound;

import oncall.domain.WorkDate;
import oncall.domain.Worker;
import oncall.domain.Workers;

import java.util.List;

public interface OncallUseCase {
    List<ResponseWorker> process(WorkDate workDate, Workers weekday, Workers holiday);

    record ResponseWorker(String name, WorkDate workDate) {
    }
}
