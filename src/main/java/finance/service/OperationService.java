package finance.service;

import finance.domain.FinanceOperationType;
import finance.domain.Operation;
import finance.repository.OperationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OperationService {
    private final OperationRepository operationRepository;
    private final BankAccountService accountService;

    public OperationService(OperationRepository operationRepository, BankAccountService accountService) {
        this.operationRepository = operationRepository;
        this.accountService = accountService;
    }

    public Operation createOperation(FinanceOperationType type, Long accountId,
                                     double amount, Long categoryId, String description) {
        accountService.getAccount(accountId);

        Operation operation = new Operation(type, accountId, amount, categoryId, description);
        Operation savedOperation = operationRepository.save(operation);

        double balanceChange = (type == FinanceOperationType.INCOME) ? amount : -amount;
        accountService.updateBalance(accountId, balanceChange);

        return savedOperation;
    }

    public Operation getOperation(Long id) {
        return operationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Не найдена операция с ID: " + id));
    }

    public List<Operation> getAllOperations() {
        return operationRepository.findAll();
    }

    public List<Operation> getOperationsByAccount(Long accountId) {
        return operationRepository.findByBankAccountId(accountId);
    }

    public List<Operation> getOperationsByPeriod(LocalDateTime start, LocalDateTime end) {
        return operationRepository.findByDateBetween(start, end);
    }

    public void deleteOperation(Long id) {
        Operation operation = getOperation(id);
        operationRepository.delete(id);

        double balanceChange = (operation.getType() == FinanceOperationType.INCOME) ?
                -operation.getAmount() : operation.getAmount();
        accountService.updateBalance(operation.getBankAccountId(), balanceChange);
    }
}
