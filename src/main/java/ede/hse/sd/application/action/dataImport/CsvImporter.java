package ede.hse.sd.application.action.dataImport;


import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.category.CategoryType;
import ede.hse.sd.dto.BankAccountDto;
import ede.hse.sd.dto.CategoryDto;
import ede.hse.sd.dto.DataDto;
import ede.hse.sd.dto.OperationDto;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.operation.OperationType;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CsvImporter extends DataImporter {

    public CsvImporter(FinanceFacadeInterface financeFacade, ConsoleOutputService outputService) {
        super(financeFacade, outputService);
    }

    @Override
    protected DataDto readData(String filePath) throws IOException, CsvValidationException {
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            List<BankAccountDto> bankAccounts = new ArrayList<>();
            List<CategoryDto> categories = new ArrayList<>();
            List<OperationDto> operations = new ArrayList<>();

            String[] header = reader.readNext();
            if (header == null) {
                outputService.printMessage("CSV file is empty or has no header.");
                return null;
            }

            Map<String, Integer> headerMap = new HashMap<>();
            for (int i = 0; i < header.length; i++) {
                headerMap.put(header[i].trim().toLowerCase(), i);
            }

            String[] nextLine;
            while ((nextLine = reader.readNext()) != null) {
                if (headerMap.containsKey("bankaccountid")) {
                    try {
                        OperationDto operation = parseOperation(nextLine, headerMap);
                        if (operation !=null){
                            operations.add(operation);
                        }

                    } catch (DateTimeParseException | IllegalArgumentException | ArrayIndexOutOfBoundsException ex){
                        outputService.printMessage("Skipping invalid Operation line: " + String.join(",", nextLine) + " Error: " + ex.getMessage());
                    }


                } else if(headerMap.containsKey("balance")) {
                    try {
                        BankAccountDto bankAccount = parseBankAccount(nextLine, headerMap);
                        if (bankAccount != null) {
                            bankAccounts.add(bankAccount);
                        }
                    } catch (NumberFormatException e) {
                        outputService.printMessage("Skipping invalid BankAccount line: " + String.join(",", nextLine));
                    }

                }
                else {
                    try{
                        CategoryDto category = parseCategory(nextLine, headerMap);
                        if (category != null) {
                            categories.add(category);
                        }

                    }catch (IllegalArgumentException e){
                        outputService.printMessage("Skipping invalid Category line: " + String.join(",", nextLine));
                    }
                }
            }

            return new DataDto(bankAccounts,categories,operations);

        }
    }

    @Override
    protected void processData(DataDto data) {
        financeFacade.importBankAccounts(data.getBankAccounts());
        financeFacade.importCategories(data.getCategories());
        financeFacade.importOperations(data.getOperations());
    }


    private BankAccountDto parseBankAccount(String[] line, Map<String, Integer> headerMap) {
        String id = line[headerMap.get("id")];
        String name = line[headerMap.get("name")];
        double balance = Double.parseDouble(line[headerMap.get("balance")]);
        return new BankAccountDto(id, name, balance);
    }


    private CategoryDto parseCategory(String[] line, Map<String, Integer> headerMap) {

        String id = line[headerMap.get("id")];
        CategoryType type = CategoryType.valueOf(line[headerMap.get("type")].toUpperCase());
        String name = line[headerMap.get("name")];
        return new CategoryDto(id, type, name);
    }


    private OperationDto parseOperation(String[] line, Map<String, Integer> headerMap) {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
        String id = line[headerMap.get("id")];
        OperationType type = OperationType.valueOf(line[headerMap.get("type")].toUpperCase());
        String bankAccountId = line[headerMap.get("bankaccountid")];
        double amount = Double.parseDouble(line[headerMap.get("amount")]);
        LocalDate date = LocalDate.parse(line[headerMap.get("date")], formatter);
        String description = line[headerMap.get("description")];
        String categoryId = line[headerMap.get("categoryid")];

        return new OperationDto(id, type, bankAccountId, amount, date, description, categoryId);
    }
}
