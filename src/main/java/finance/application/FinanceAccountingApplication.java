package finance.application;

import finance.command.*;
import finance.io.DataExporter;
import finance.io.JsonExportVisitor;
import finance.service.AnalyticsService;
import finance.service.FinancialFacade;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;


@SpringBootApplication(scanBasePackages = "finance")
public class FinanceAccountingApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinanceAccountingApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(FinancialFacade financialFacade,
                                  AnalyticsService analyticsService,
                                  DataExporter dataExporter,
                                  JsonExportVisitor jsonExportVisitor) {
        return args -> {
            System.out.println("=== HSE Bank Finance Accounting ===");

            //демонстрация работы фасада
            demonstrateFacade(financialFacade);

            //демонстрация аналитики
            demonstrateAnalytics(analyticsService);

            //демонстрация команд (создаем вручную)
            demonstrateCommands(financialFacade);

            //демонстрация экспорта
            demonstrateExport(dataExporter, jsonExportVisitor);

            System.out.println("=== Demo completed ===");
        };
    }

    private void demonstrateFacade(FinancialFacade facade) {
        System.out.println("\n--- Тестируем фасад ---");

        facade.initializeUserData("Основной счет");

        var account = facade.createAccount("Накопительный счет", 5000.0);
        System.out.println("Создан счёт " + account.getName() + " с балансом " + account.getBalance());

        var accounts = facade.getAllAccounts();
        System.out.println("Всего счетов: " + accounts.size());
    }

    private void demonstrateAnalytics(AnalyticsService analytics) {
        System.out.println("\n--- Тестируем аналитики ---");

        LocalDateTime start = LocalDateTime.now().minus(1, ChronoUnit.DAYS);
        LocalDateTime end = LocalDateTime.now().plus(1, ChronoUnit.DAYS);

        var availableReports = analytics.getAvailableReports();
        System.out.println("Доступные сообщения: " + availableReports);

        for (String reportType : availableReports) {
            try {
                var result = analytics.generateReport(reportType, start, end);
                System.out.println(reportType + ": " + result);
            } catch (Exception e) {
                System.out.println("Возникла ошибка " + reportType + ": " + e.getMessage());
            }
        }
    }

    private void demonstrateCommands(FinancialFacade facade) {
        System.out.println("\n--- Тестируем команды ---");

        // Создаем команды вручную (без Spring)
        var createAccountCmd = new CreateAccountCommand(facade, "Командный счет", 3000.0);
        createAccountCmd.execute();
        System.out.println("Команда выполнена: " + createAccountCmd.getName());

        // Создаем декоратор вручную
        var timedCommand = new TimingCommandDecorator(
                new CreateAccountCommand(facade, "Таймер-счет", 4000.0)
        );
        timedCommand.execute();
    }

    private void demonstrateExport(DataExporter exporter, JsonExportVisitor visitor) {
        System.out.println("\n--- Тестируем экспорт ---");

        try {
            String jsonExport = exporter.exportData(visitor);
            System.out.println("Пример экспорта JSON:");
            System.out.println(jsonExport.substring(0, Math.min(200, jsonExport.length())) + "...");
        } catch (Exception e) {
            System.out.println("Экспорт не удался: " + e.getMessage());
        }
    }
}

