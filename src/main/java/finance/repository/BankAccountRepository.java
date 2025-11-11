package finance.repository;

import finance.domain.BankAccount;
import java.util.List;
import java.util.Optional;

public interface BankAccountRepository {
    BankAccount save(BankAccount account);
    Optional<BankAccount> findById(Long id);
    List<BankAccount> findAll();
    void delete(Long id);
    boolean existsById(Long id);
}
