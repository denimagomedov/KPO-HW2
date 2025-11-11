package finance.io;

import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import finance.domain.BankAccount;
import finance.domain.Category;
import finance.domain.FinanceOperationType;
import finance.domain.Operation;
import finance.service.BankAccountService;
import finance.service.CategoryService;
import finance.service.OperationService;
import org.springframework.stereotype.Component;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@Component
public class CsvDataImporter extends DataImporter {
    private final CsvMapper csvMapper;

    public CsvDataImporter(BankAccountService accountService,
                           CategoryService categoryService,
                           OperationService operationService) {
        super(accountService, categoryService, operationService);
        this.csvMapper = new CsvMapper();
    }

    @Override
    protected String readFile(String filePath) {
        try {
            return new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (Exception e) {
            throw new RuntimeException("Не удалось прочитать CSV файл", e);
        }
    }

    @Override
    protected ImportData parseData(String content) {
        List<BankAccount> accounts = new ArrayList<>();
        List<Category> categories = new ArrayList<>();
        List<Operation> operations = new ArrayList<>();

        //демонстративный вариант парсинга в CSV
        accounts.add(new BankAccount("CSV Import Account", 1000.0));
        categories.add(new Category(FinanceOperationType.INCOME, "CSV Income"));

        return new ImportData(accounts, categories, operations);
    }
}