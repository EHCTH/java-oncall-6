package oncall.domain;

public enum WorkType {
    WEEK_DAY {
        @Override
        public WorkType inverse() {
            return WEEKEND;
        }
    },
    WEEKEND;
    public WorkType inverse() {
        return WEEK_DAY;
    }
}
