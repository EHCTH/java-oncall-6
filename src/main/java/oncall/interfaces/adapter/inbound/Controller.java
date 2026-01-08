package oncall.interfaces.adapter.inbound;

import oncall.application.port.inbound.OncallUseCase;
import oncall.domain.WorkDate;
import oncall.domain.Workers;

import java.util.List;
import java.util.function.Supplier;

public class Controller {
    private final OncallUseCase useCase;
    private final InputView inputView;
    private final OutputView outputView;

    public Controller(OncallUseCase useCase, InputView inputView, OutputView outputView) {
        this.useCase = useCase;
        this.inputView = inputView;
        this.outputView = outputView;
    }
    public void run() {
        WorkDate workDate = getRetryUntilSuccess(inputView::promptWorkDate);
        Workers weekDayWorkers = getRetryUntilSuccess(inputView::promptWeekDayWorkers);
        Workers weekendWorkers = getRetryUntilSuccess(inputView::promptWeekendWorkers);
        List<OncallUseCase.ResponseWorker> process = useCase.process(workDate, weekDayWorkers, weekendWorkers);
        outputView.display(process);
    }

    private <T> T getRetryUntilSuccess(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void runRetryUntilSuccess(Runnable task) {
        while (true) {
            try {
                task.run();
                return;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
