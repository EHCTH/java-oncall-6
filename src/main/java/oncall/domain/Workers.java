package oncall.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Workers {
    private final WorkType workType;
    private final List<Name> workerList;
    private int targetCount = 0;

    public Workers(WorkType workType, List<Name> workerList) {
        validateWorkerList(workerList);
        this.workType = workType;
        this.workerList = workerList;
    }

    public WorkType getWorkType() {
        return workType;
    }

    public Name computeWorker(Workers inversWorkers) {
        Name inversName = inversWorkers.currentWorker();
        Name name = currentWorker();
        if (isEqualsName(inversName)) {
            inversWorkers.swap();
        }
        increaseTargetCount();
        return name;
    }

    public Name currentWorker() {
        return workerList.get(targetCount);
    }

    private void increaseTargetCount() {
        this.targetCount = (targetCount + 1) % workerList.size();
    }

    private boolean isEqualsName(Name other) {
        return workerList.get(targetCount).equals(other);
    }

    private void swap() {
        Collections.swap(workerList, targetCount, (targetCount + 1) % workerList.size());
    }

    private void validateWorkerList(List<Name> names) {
        if (names.size() < 5 || names.size() > 35) {
            throw new IllegalArgumentException("[ERROR] 인원은 최소 5명 이상 최대 35이하 입니다");
        }
        if (new HashSet<>(names).size() != names.size()) {
            throw new IllegalArgumentException("[ERROR] 중복된 인원이 있습니다");
        }
    }


}
