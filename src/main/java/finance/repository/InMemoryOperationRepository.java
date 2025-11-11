package finance.repository;

import finance.domain.Operation;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryOperationRepository implements OperationRepository {
    private final Map<Long, Operation> operations = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Operation save(Operation operation) {
        if (operation.getId() == null) {
            operation.setId(idGenerator.getAndIncrement());
        }
        operations.put(operation.getId(), operation);
        return operation;
    }

    @Override
    public Optional<Operation> findById(Long id) {
        return Optional.ofNullable(operations.get(id));
    }

    @Override
    public List<Operation> findAll() {
        return new ArrayList<>(operations.values());
    }

    @Override
    public List<Operation> findByBankAccountId(Long bankAccountId) {
        return operations.values().stream()
                .filter(op -> Objects.equals(op.getBankAccountId(), bankAccountId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Operation> findByDateBetween(LocalDateTime start, LocalDateTime end) {
        return operations.values().stream()
                .filter(op -> !op.getDate().isBefore(start) && !op.getDate().isAfter(end))
                .collect(Collectors.toList());
    }

    @Override
    public List<Operation> findByCategoryId(Long categoryId) {
        return operations.values().stream()
                .filter(op -> Objects.equals(op.getCategoryId(), categoryId))
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        operations.remove(id);
    }
}
