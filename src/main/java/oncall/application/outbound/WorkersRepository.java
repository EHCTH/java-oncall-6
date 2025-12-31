package oncall.application.outbound;

import oncall.domain.WorkType;
import oncall.domain.Workers;

public interface WorkersRepository {
    void save(Workers workers);
    Workers findByType(WorkType workType);

}
