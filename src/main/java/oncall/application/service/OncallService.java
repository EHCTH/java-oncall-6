package oncall.application.service;

import oncall.application.inbound.OncallUseCase;
import oncall.application.outbound.WorkersRepository;
import oncall.domain.Name;
import oncall.domain.WorkDate;
import oncall.domain.WorkType;
import oncall.domain.Workers;

import java.time.LocalDate;
import java.util.List;

public class OncallService implements OncallUseCase {
    private final WorkersRepository repository;

    public OncallService(WorkersRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Response> run(LocalDate localDate) {
        WorkDate workDate = new WorkDate(localDate);
        return workDate.dates()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public void init(Workers weekDay, Workers weekend) {
        repository.save(weekDay);
        repository.save(weekend);
    }

    private Response toResponse(WorkDate workDate) {
        Name name = findByWorkDate(workDate);
        return new Response(workDate, name);
    }

    private Name findByWorkDate(WorkDate workDate) {
        WorkType workType = workDate.computeWorkType();

        Workers workers = repository.findByType(workType);
        Workers inversWorkers = repository.findByType(workType.inverse());
        return workers.computeWorker(inversWorkers);
    }
}
