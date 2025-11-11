package finance.repository;

import finance.domain.Category;
import finance.domain.FinanceOperationType;
import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    Category save(Category category);
    Optional<Category> findById(Long id);
    List<Category> findAll();
    List<Category> findByType(FinanceOperationType type);
    void delete(Long id);
}