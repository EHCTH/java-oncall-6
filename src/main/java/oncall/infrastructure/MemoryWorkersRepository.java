package oncall.infrastructure;

import oncall.application.outbound.WorkersRepository;
import oncall.domain.WorkType;
import oncall.domain.Workers;

import java.util.HashMap;
import java.util.Map;

public class MemoryWorkersRepository implements WorkersRepository {
    private final Map<WorkType, Workers> store = new HashMap<>();

    @Override
    public void save(Workers workers) {
        store.put(workers.getWorkType(), workers);
    }

    @Override
    public Workers findByType(WorkType workType) {
        return store.get(workType);
    }
}
