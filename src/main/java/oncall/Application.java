package oncall;

import oncall.bootstrap.AppConfig;
import oncall.interfaces.inbound.Controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Application {
    public static void main(String[] args) {
//        AppConfig appConfig = new AppConfig();
//        Controller controller = appConfig.controller();
//        controller.run();

        LocalDateTime localDateTime = LocalDateTime.of(2025, 12, 31, 8, 5);
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:m");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy");

        System.out.println(localDateTime.format(formatter));
    }
}
