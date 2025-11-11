package finance.repository;

import finance.domain.Operation;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OperationRepository {
    Operation save(Operation operation);
    Optional<Operation> findById(Long id);
    List<Operation> findAll();
    List<Operation> findByBankAccountId(Long bankAccountId);
    List<Operation> findByDateBetween(LocalDateTime start, LocalDateTime end);
    List<Operation> findByCategoryId(Long categoryId);
    void delete(Long id);
}
