package finance.service;

import finance.domain.Operation;
import finance.service.analytics.AnalyticsStrategy;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {
    private final OperationService operationService;
    private final Map<String, AnalyticsStrategy> strategies;

    public AnalyticsService(OperationService operationService,
                            List<AnalyticsStrategy> strategyList) {
        this.operationService = operationService;
        this.strategies = strategyList.stream()
                .collect(java.util.stream.Collectors.toMap(
                        AnalyticsStrategy::getName,
                        strategy -> strategy
                ));
    }

    public Object generateReport(String reportType, LocalDateTime start, LocalDateTime end) {
        List<Operation> operations = operationService.getOperationsByPeriod(start, end);
        AnalyticsStrategy strategy = strategies.get(reportType);

        if (strategy == null) {
            throw new IllegalArgumentException("Unknown report type: " + reportType);
        }

        return strategy.analyze(operations);
    }

    public List<String> getAvailableReports() {
        return List.copyOf(strategies.keySet());
    }
}
