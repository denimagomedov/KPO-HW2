package finance.service.analytics;

import finance.domain.Operation;
import java.util.List;
import java.util.Map;

public interface AnalyticsStrategy {
    String getName();
    Object analyze(List<Operation> operations);
}
