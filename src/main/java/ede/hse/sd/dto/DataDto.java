package ede.hse.sd.dto;

import java.util.List;
public class DataDto {
    public List<BankAccountDto> bankAccounts;
    public List<CategoryDto> categories;
    public List<OperationDto> operations;

    public DataDto() {}
    public DataDto(List<BankAccountDto> bankAccounts, List<CategoryDto> categories, List<OperationDto> operations){
        this.bankAccounts = bankAccounts;
        this.categories = categories;
        this.operations = operations;
    }

    public List<BankAccountDto> getBankAccounts() {
        return bankAccounts;
    }

    public void setBankAccounts(List<BankAccountDto> bankAccounts) {
        this.bankAccounts = bankAccounts;
    }

    public List<CategoryDto> getCategories() {
        return categories;
    }

    public void setCategories(List<CategoryDto> categories) {
        this.categories = categories;
    }

    public List<OperationDto> getOperations() {
        return operations;
    }

    public void setOperations(List<OperationDto> operations) {
        this.operations = operations;
    }
}