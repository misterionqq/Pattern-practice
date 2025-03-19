package ede.hse.sd.export;

import com.opencsv.CSVWriter;
import ede.hse.sd.dto.BankAccountDto;
import ede.hse.sd.dto.CategoryDto;
import ede.hse.sd.dto.DataDto;
import ede.hse.sd.dto.OperationDto;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class CsvDataVisitor implements DataVisitor {
    @Override
    public void visit(DataDto data, String filePath) {
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            writer.writeNext(new String[]{"id", "name", "balance"});
            for (BankAccountDto account : data.bankAccounts) {
                writer.writeNext(new String[]{account.id, account.name, String.valueOf(account.balance)});
            }

            writer.writeNext(new String[]{"id", "type", "name"});
            for (CategoryDto category : data.categories) {
                writer.writeNext(new String[]{category.id, category.type.toString(), category.name});
            }

            writer.writeNext(new String[]{"id", "type", "bankAccountId", "amount", "date", "description", "categoryId"});
            for (OperationDto operation : data.operations) {
                writer.writeNext(new String[]{
                        operation.id,
                        operation.type.toString(),
                        operation.bankAccountId,
                        String.valueOf(operation.amount),
                        operation.date.toString(),
                        operation.description,
                        operation.categoryId
                });
            }
        } catch (IOException e) {
            throw new RuntimeException("Error writing CSV to file: " + filePath, e);
        }
    }
}