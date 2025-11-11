package finance.repository;

import finance.domain.Category;
import finance.domain.FinanceOperationType;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryCategoryRepository implements CategoryRepository {
    private final Map<Long, Category> categories = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Category save(Category category) {
        if (category.getId() == null) {
            category.setId(idGenerator.getAndIncrement());
        }
        categories.put(category.getId(), category);
        return category;
    }

    @Override
    public Optional<Category> findById(Long id) {
        return Optional.ofNullable(categories.get(id));
    }

    @Override
    public List<Category> findAll() {
        return new ArrayList<>(categories.values());
    }

    @Override
    public List<Category> findByType(FinanceOperationType type) {
        return categories.values().stream()
                .filter(category -> category.getType() == type)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        categories.remove(id);
    }
}
