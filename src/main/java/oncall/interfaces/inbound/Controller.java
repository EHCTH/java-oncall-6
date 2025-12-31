package oncall.interfaces.inbound;

import oncall.application.inbound.OncallUseCase;
import oncall.domain.Name;
import oncall.domain.Workers;
import oncall.interfaces.outbound.InputView;
import oncall.interfaces.outbound.OutputView;

import java.time.LocalDate;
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
        LocalDate localDate = get(inputView::promptWorkDate);
        init();
        List<OncallUseCase.Response> responses = useCase.run(localDate);
        outputView.display(responses);
    }
    private void init() {
        run(() -> {
                    Workers weekDayWorker = inputView.promptWeekDayWorker();
                    Workers weekendWorker = inputView.promptWeekendWorker();
                    useCase.init(weekDayWorker, weekendWorker);
                }
        );
    }
    private <T> T get(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    private void run(Runnable runnable) {
        while (true) {
            try {
                runnable.run();
                return;
            }catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
