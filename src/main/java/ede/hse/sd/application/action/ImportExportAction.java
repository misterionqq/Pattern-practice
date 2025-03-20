package ede.hse.sd.application.action;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import ede.hse.sd.application.BaseAction;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.dto.BankAccountDto;
import ede.hse.sd.dto.CategoryDto;
import ede.hse.sd.dto.DataDto;
import ede.hse.sd.dto.OperationDto;
import ede.hse.sd.export.CsvDataVisitor;
import ede.hse.sd.export.JsonDataVisitor;
import ede.hse.sd.export.YamlDataVisitor;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.operation.OperationType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@Component
public class ImportExportAction extends BaseAction {
    private final CsvDataVisitor csvDataVisitor;
    private final JsonDataVisitor jsonDataVisitor;
    private final YamlDataVisitor yamlDataVisitor;

    @Autowired
    public ImportExportAction(FinanceFacadeInterface financeFacade, ConsoleInputService inputService,
                              ConsoleOutputService outputService, CsvDataVisitor csvDataVisitor,
                              JsonDataVisitor jsonDataVisitor, YamlDataVisitor yamlDataVisitor) {
        super(financeFacade, inputService, outputService);
        this.csvDataVisitor = csvDataVisitor;
        this.jsonDataVisitor = jsonDataVisitor;
        this.yamlDataVisitor = yamlDataVisitor;
    }
    @Override
    protected void getInput() {
    }

    @Override
    protected void process() {
        outputService.printMessage("\nImport/Export Menu:");
        outputService.printMessage("1. Export to CSV");
        outputService.printMessage("2. Export to JSON");
        outputService.printMessage("3. Export to YAML");
        outputService.printMessage("4. Import from CSV");
        outputService.printMessage("5. Import from JSON");
        outputService.printMessage("6. Import from YAML");
        outputService.printMessage("0. Back to Main Menu");

        int choice = inputService.readInt("Enter your choice: ");
        String filePath;
        switch (choice) {
            case 1:
                filePath = inputService.readString("Enter file path for CSV export: ");
                financeFacade.exportData(csvDataVisitor, filePath);
                break;
            case 2:
                filePath = inputService.readString("Enter file path for JSON export: ");
                financeFacade.exportData(jsonDataVisitor, filePath);
                break;
            case 3:
                filePath = inputService.readString("Enter file path for YAML export: ");
                financeFacade.exportData(yamlDataVisitor, filePath);
                break;
            case 4:
                filePath = inputService.readString("Enter file path for CSV import: ");
                importFromCsv(filePath);
                break;
            case 5:
                filePath = inputService.readString("Enter file path for JSON import: ");
                importFromJson(filePath);
                break;
            case 6:
                filePath = inputService.readString("Enter file path for YAML import: ");
                importFromYaml(filePath);
                break;
            case 0:
                return;
            default:
                outputService.printMessage("Invalid choice.");
        }
    }

    @Override
    protected void showOutput() {
        outputService.printMessage("Operation completed.");
    }
    private void importFromCsv(String filePath) {
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            List<BankAccountDto> bankAccounts = new ArrayList<>();
            List<CategoryDto> categories = new ArrayList<>();
            List<OperationDto> operations = new ArrayList<>();
            String[] nextLine;
            String section = null;

            while ((nextLine = reader.readNext()) != null) {
                if(nextLine.length > 0){
                    switch (nextLine[0]){
                        case "id":
                            if (nextLine.length > 1) {
                                switch (nextLine[1]) {
                                    case "name":
                                        if (nextLine.length > 2 && nextLine[2].equals("balance")) {
                                            section = "BankAccounts";
                                        } else {
                                            section = "Categories";
                                        }
                                }
                            }
                            break;
                        case "type":
                             section = "Operations";
                             break;
                        default:
                             section = null;
                    }
                }
                if (section == null) continue;

                switch (section) {
                    case "BankAccounts":
                        if (nextLine.length == 3) {
                            try {
                                String id = nextLine[0];
                                String name = nextLine[1];
                                double balance = Double.parseDouble(nextLine[2]);
                                bankAccounts.add(new BankAccountDto(id, name, balance));
                            } catch (NumberFormatException e){
                                outputService.printMessage("Skipping invalid BankAccount line: " + String.join(",", nextLine));
                            }
                        }
                        break;
                    case "Categories":
                        if (nextLine.length == 3) {
                            try {
                                String id = nextLine[0];
                                CategoryType type = CategoryType.valueOf(nextLine[1]);
                                String name = nextLine[2];
                                categories.add(new CategoryDto(id, type, name));
                            } catch (IllegalArgumentException e){
                                outputService.printMessage("Skipping invalid Category line: " + String.join(",", nextLine));
                            }
                        }
                        break;
                    case "Operations":
                        if (nextLine.length == 7) {
                            try {
                                String id = nextLine[0];
                                OperationType type = OperationType.valueOf(nextLine[1]);
                                String bankAccountId = nextLine[2];
                                double amount = Double.parseDouble(nextLine[3]);
                                LocalDate date = LocalDate.parse(nextLine[4], DateTimeFormatter.ISO_LOCAL_DATE);
                                String description = nextLine[5];
                                String categoryId = nextLine[6];
                                operations.add(new OperationDto(id, type, bankAccountId, amount, date, description, categoryId));
                            }  catch (IllegalArgumentException e) {
                                outputService.printMessage("Data import error: " + e.getMessage());
                            }
                        }
                        break;
                }
            }
            financeFacade.importBankAccounts(bankAccounts);
            financeFacade.importCategories(categories);
            financeFacade.importOperations(operations);

        } catch (IOException | CsvValidationException e) {
            outputService.printMessage("Error reading CSV file: " + e.getMessage());
        }
    }

    private void importFromJson(String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        try {
            DataDto dataDto = mapper.readValue(new File(filePath), new TypeReference<DataDto>() {});
            financeFacade.importBankAccounts(dataDto.bankAccounts);
            financeFacade.importCategories(dataDto.categories);
            financeFacade.importOperations(dataDto.operations);

        } catch (IOException e) {
            outputService.printMessage("Error reading JSON file: " + e.getMessage());
        }
    }


    private void importFromYaml(String filePath) {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        try {
            DataDto dataDto = mapper.readValue(new File(filePath), new TypeReference<DataDto>() {});
            financeFacade.importBankAccounts(dataDto.bankAccounts);
            financeFacade.importCategories(dataDto.categories);
            financeFacade.importOperations(dataDto.operations);
        } catch (IOException e) {
            outputService.printMessage("Error reading YAML file: " + e.getMessage());
        }
    }
}