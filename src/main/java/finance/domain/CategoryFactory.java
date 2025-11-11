package finance.domain;

import org.springframework.stereotype.Component;

@Component
public class CategoryFactory {
    public Category createCategory(FinanceOperationType type, String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя категории не может быть пустым");
        }
        return new Category(type, name);
    }
}
