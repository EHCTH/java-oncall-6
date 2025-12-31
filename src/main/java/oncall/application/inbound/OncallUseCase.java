package oncall.application.inbound;

import oncall.domain.Name;
import oncall.domain.WorkDate;
import oncall.domain.Workers;

import java.time.LocalDate;
import java.util.List;

public interface OncallUseCase {

    List<Response> run(LocalDate localDate);

    void init(Workers weekDay, Workers weekend);
    record Response(WorkDate workDate, Name name) {}


}
