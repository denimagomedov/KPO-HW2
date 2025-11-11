package finance.domain;

import org.springframework.stereotype.Component;

@Component
public class BankAccountFactory {
    public BankAccount createAccount(String name, double initialBalance) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Баланс не может быть отрицательным");
        }
        return new BankAccount(name, initialBalance);
    }
}
