package finance.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import finance.service.BankAccountService;
import finance.service.CategoryService;
import finance.service.OperationService;
import org.springframework.stereotype.Component;
import java.nio.file.Files;
import java.nio.file.Paths;

@Component
public class JsonDataImporter extends DataImporter {
    private final ObjectMapper objectMapper;

    public JsonDataImporter(BankAccountService accountService,
                            CategoryService categoryService,
                            OperationService operationService,
                            ObjectMapper objectMapper) {
        super(accountService, categoryService, operationService);
        this.objectMapper = objectMapper;
    }

    @Override
    protected String readFile(String filePath) {
        try {
            return new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (Exception e) {
            throw new RuntimeException("Не удалось прочитать JSON файл", e);
        }
    }

    @Override
    protected ImportData parseData(String content) {
        try {
            return objectMapper.readValue(content, ImportData.class);
        } catch (Exception e) {
            throw new RuntimeException("Не удалось распарсить JSON файл", e);
        }
    }
}
