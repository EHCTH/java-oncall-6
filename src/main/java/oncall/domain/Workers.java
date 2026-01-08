package oncall.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Workers {
    private final WorkType workType;
    private final List<Worker> workers;
    private int currentCount = 0;

    public Workers(WorkType workType, List<Worker> workers) {
        validate(workers);
        this.workType = workType;
        this.workers = new ArrayList<>(workers);
    }

    public WorkType getWorkType() {
        return workType;
    }

    public Worker computeWork(Workers other) {
        if (isTwiceWork(other)) {
            other.swap();
        }
        Worker current = current();
        increaseCount();
        return current;
    }

    public void swap() {
        Collections.swap(workers, currentCount, (currentCount + 1) % size());
    }

    private boolean isTwiceWork(Workers other) {
        Worker otherCurrentWorker = other.current();
        return current().equals(otherCurrentWorker);
    }

    private int size() {
        return workers.size();
    }

    private void increaseCount() {
        this.currentCount = (currentCount + 1) % size();
    }

    private Worker current() {
        return workers.get(currentCount);
    }

    private void validate(List<Worker> workers) {
        validateDuplicate(workers);
        validateSize(workers);
    }
    private void validateDuplicate(List<Worker> workers) {
        int size = workers.size();
        if (new HashSet<>(workers).size() != size) {
            throw new IllegalArgumentException("[ERROR] 중복된 이름이 있습니다");
        }
    }
    private void validateSize(List<Worker> workers) {
        if (workers.size() < 5 || workers.size() > 35) {
            throw new IllegalArgumentException("[ERROR] 인원 편성은 최소 5이상 35이하입니다");
        }
    }


}
