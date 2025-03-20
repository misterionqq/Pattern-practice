package ede.hse.sd.export;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import ede.hse.sd.dto.BankAccountDto;
import ede.hse.sd.dto.CategoryDto;
import ede.hse.sd.dto.DataDto;
import ede.hse.sd.dto.OperationDto;
import ede.hse.sd.operation.OperationType;
import ede.hse.sd.category.CategoryType;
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
import static org.junit.jupiter.api.Assertions.assertThrows;

class YamlDataVisitorTest {
    private YamlDataVisitor visitor;
    private DataDto dataDto;

    private ObjectMapper mapper;

    @BeforeEach
    void setUp() {
        visitor = new YamlDataVisitor();
        mapper = new ObjectMapper(new YAMLFactory());
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        BankAccountDto account1 = new BankAccountDto("1", "Account1", 100.0);
        BankAccountDto account2 = new BankAccountDto("2", "Account2", 200.0);
        CategoryDto category1 = new CategoryDto("1", CategoryType.INCOME, "Salary");
        CategoryDto category2 = new CategoryDto("2", CategoryType.EXPENSE, "Food");
        OperationDto operation1 = new OperationDto("1", OperationType.INCOME, "1", 50.0, LocalDate.of(2024, 1, 15), "Test1", "1");
        OperationDto operation2 = new OperationDto("2", OperationType.EXPENSE, "2", 25.0, LocalDate.of(2024, 1, 20), "Test2", "2");
        dataDto = new DataDto(Arrays.asList(account1, account2), Arrays.asList(category1, category2), Arrays.asList(operation1, operation2));
    }

    @Test
    void visit_ValidData_WritesYaml(@TempDir Path tempDir) throws IOException {
        Path filePath = tempDir.resolve("test.yaml");
        visitor.visit(dataDto, filePath.toString());

        JsonNode root = mapper.readTree(filePath.toFile());

        assertNotNull(root);
        assertTrue(root.has("bankAccounts"));
        assertTrue(root.has("categories"));
        assertTrue(root.has("operations"));

        assertEquals(2, root.get("bankAccounts").size());
        assertEquals("Account1", root.get("bankAccounts").get(0).get("name").asText());

        assertEquals(2, root.get("categories").size());
        assertEquals("Salary", root.get("categories").get(0).get("name").asText());

        assertEquals(2, root.get("operations").size());
        assertEquals("Test1", root.get("operations").get(0).get("description").asText());
    }

    @Test
    void visit_EmptyData_WritesYaml(@TempDir Path tempDir) throws IOException {
        Path filePath = tempDir.resolve("empty.yaml");
        DataDto emptyData = new DataDto(List.of(), List.of(), List.of());

        visitor.visit(emptyData, filePath.toString());

        JsonNode root = mapper.readTree(filePath.toFile());
        assertNotNull(root);
        assertTrue(root.has("bankAccounts"));
        assertTrue(root.has("categories"));
        assertTrue(root.has("operations"));
        assertTrue(root.get("bankAccounts").isEmpty());
        assertTrue(root.get("categories").isEmpty());
        assertTrue(root.get("operations").isEmpty());
    }

    @Test
    void visit_IOException_ThrowsRuntimeException(@TempDir Path tempDir) {
        Path filePath = tempDir.resolve("readonly.yaml");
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