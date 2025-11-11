package finance.service;

import finance.domain.BankAccount;
import finance.repository.BankAccountRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BankAccountService {
    private final BankAccountRepository accountRepository;

    public BankAccountService(BankAccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public BankAccount createAccount(String name, double initialBalance) {
        BankAccount account = new BankAccount(name, initialBalance);
        return accountRepository.save(account);
    }

    public BankAccount getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Не найден счёт с ID: " + id));
    }

    public List<BankAccount> getAllAccounts() {
        return accountRepository.findAll();
    }

    public void deleteAccount(Long id) {
        accountRepository.delete(id);
    }

    public void updateBalance(Long accountId, double amount) {
        BankAccount account = getAccount(accountId);
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
    }
}
