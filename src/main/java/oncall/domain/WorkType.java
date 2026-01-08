package oncall.domain;

public enum WorkType {
    WORK_DATE, HOLI_DAY;

    public WorkType inverse() {
        if (this == WORK_DATE) {
            return HOLI_DAY;
        }
        return WORK_DATE;
    }
}
