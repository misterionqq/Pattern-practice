package ede.hse.sd.export;

import ede.hse.sd.dto.BankAccountDto;
import ede.hse.sd.dto.CategoryDto;
import ede.hse.sd.dto.DataDto;
import ede.hse.sd.dto.OperationDto;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.operation.OperationType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvDataVisitorTest {

    private CsvDataVisitor visitor;
    private DataDto dataDto;

    @BeforeEach
    void setUp() {
        visitor = new CsvDataVisitor();
        BankAccountDto account1 = new BankAccountDto("1", "Account1", 100.0);
        BankAccountDto account2 = new BankAccountDto("2", "Account2", 200.0);

        CategoryDto category1 = new CategoryDto("1", CategoryType.INCOME, "Salary");
        CategoryDto category2 = new CategoryDto("2", CategoryType.EXPENSE, "Food");

        OperationDto operation1 = new OperationDto("1", OperationType.INCOME, "1", 50.0, LocalDate.of(2024, 1, 15), "Test1", "1");
        OperationDto operation2 = new OperationDto("2", OperationType.EXPENSE, "2", 25.0, LocalDate.of(2024, 1, 20), "Test2", "2");

        dataDto = new DataDto(
                Arrays.asList(account1, account2),
                Arrays.asList(category1, category2),
                Arrays.asList(operation1, operation2)
        );
    }

    @Test
    void visit_ValidData_WritesCsv(@TempDir Path tempDir) throws IOException {
        Path filePath = tempDir.resolve("test.csv");

        visitor.visit(dataDto, filePath.toString());

        List<String> lines = Files.readAllLines(filePath);
        assertNotNull(lines);
        assertFalse(lines.isEmpty());

        assertEquals("\"id\",\"name\",\"balance\"", lines.get(0));
        assertEquals("\"1\",\"Account1\",\"100.0\"", lines.get(1));
        assertEquals("\"2\",\"Account2\",\"200.0\"", lines.get(2));
        assertEquals("\"id\",\"type\",\"name\"", lines.get(3));
        assertEquals("\"1\",\"INCOME\",\"Salary\"", lines.get(4));
        assertEquals("\"2\",\"EXPENSE\",\"Food\"", lines.get(5));
        assertEquals("\"id\",\"type\",\"bankAccountId\",\"amount\",\"date\",\"description\",\"categoryId\"", lines.get(6));
        assertEquals("\"1\",\"INCOME\",\"1\",\"50.0\",\"2024-01-15\",\"Test1\",\"1\"", lines.get(7));
        assertEquals("\"2\",\"EXPENSE\",\"2\",\"25.0\",\"2024-01-20\",\"Test2\",\"2\"", lines.get(8));
    }

    @Test
    void visit_EmptyData_WritesHeaders(@TempDir Path tempDir) throws IOException {
        Path filePath = tempDir.resolve("empty.csv");
        DataDto emptyData = new DataDto(List.of(), List.of(), List.of());

        visitor.visit(emptyData, filePath.toString());

        List<String> lines = Files.readAllLines(filePath);
        assertNotNull(lines);
        assertEquals(3, lines.size());
        assertEquals("\"id\",\"name\",\"balance\"", lines.get(0));
        assertEquals("\"id\",\"type\",\"name\"", lines.get(1));
        assertEquals("\"id\",\"type\",\"bankAccountId\",\"amount\",\"date\",\"description\",\"categoryId\"", lines.get(2));

    }


    @Test
    void visit_IOException_ThrowsRuntimeException(@TempDir Path tempDir) {
        Path filePath = tempDir.resolve("readonly.csv");
        try {
            Files.createFile(filePath);
        } catch (IOException e) {
            fail("Couldn't set up test file");
        }
        File file = filePath.toFile();
        file.setReadOnly();

        assertThrows(RuntimeException.class, () -> visitor.visit(dataDto, filePath.toString()));

        file.setWritable(true);

    }
}