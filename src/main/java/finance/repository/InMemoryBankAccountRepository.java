package finance.repository;

import finance.domain.BankAccount;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryBankAccountRepository implements BankAccountRepository {
    private final Map<Long, BankAccount> accounts = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public BankAccount save(BankAccount account) {
        if (account.getId() == null) {
            account.setId(idGenerator.getAndIncrement());
        }
        accounts.put(account.getId(), account);
        return account;
    }

    @Override
    public Optional<BankAccount> findById(Long id) {
        return Optional.ofNullable(accounts.get(id));
    }

    @Override
    public List<BankAccount> findAll() {
        return new ArrayList<>(accounts.values());
    }

    @Override
    public void delete(Long id) {
        accounts.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return accounts.containsKey(id);
    }
}
