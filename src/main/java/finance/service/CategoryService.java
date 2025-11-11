package finance.service;

import finance.domain.Category;
import finance.domain.FinanceOperationType;
import finance.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(FinanceOperationType type, String name) {
        Category category = new Category(type, name);
        return categoryRepository.save(category);
    }

    public Category getCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public List<Category> getCategoriesByType(FinanceOperationType type) {
        return categoryRepository.findByType(type);
    }

    public void deleteCategory(Long id) {
        categoryRepository.delete(id);
    }
}
