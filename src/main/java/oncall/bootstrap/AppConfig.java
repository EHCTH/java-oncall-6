package oncall.bootstrap;

import oncall.application.port.inbound.OncallUseCase;
import oncall.application.service.OncallService;
import oncall.interfaces.adapter.inbound.Controller;
import oncall.interfaces.adapter.inbound.InputView;
import oncall.interfaces.adapter.inbound.OutputView;

public class AppConfig {
    private final OncallUseCase oncallUseCase = new OncallService();
    public Controller controller() {
        return new Controller(oncallUseCase, new InputView(), new OutputView());
    }
}
