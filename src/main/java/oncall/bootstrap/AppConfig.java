package oncall.bootstrap;

import oncall.application.inbound.OncallUseCase;
import oncall.application.outbound.WorkersRepository;
import oncall.application.service.OncallService;
import oncall.infrastructure.MemoryWorkersRepository;
import oncall.interfaces.inbound.Controller;
import oncall.interfaces.outbound.InputView;
import oncall.interfaces.outbound.OutputView;

public class AppConfig {
    private final WorkersRepository repository = new MemoryWorkersRepository();
    private final OncallUseCase useCase = new OncallService(repository);

    public Controller controller() {
        return new Controller(useCase, new InputView(), new OutputView());
    }
}
