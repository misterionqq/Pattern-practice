package ede.hse.sd;

import ede.hse.sd.application.ApplicationService;
import ede.hse.sd.application.ConsoleInputService;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.application.action.ImportExportAction;
import ede.hse.sd.export.CsvDataVisitor;
import ede.hse.sd.export.JsonDataVisitor;
import ede.hse.sd.export.YamlDataVisitor;
import ede.hse.sd.facade.FinanceFacade;
import ede.hse.sd.facade.FinanceFacadeInterface;
import ede.hse.sd.facade.FinanceFacadeProxy;
import ede.hse.sd.service.BankAccountService;
import ede.hse.sd.service.CategoryService;
import ede.hse.sd.service.OperationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("ede.hse.sd")
public class AppConfig {

    @Bean
    public ConsoleInputService consoleInputService() {
        return new ConsoleInputService();
    }

    @Bean
    public ConsoleOutputService consoleOutputService() {
        return new ConsoleOutputService();
    }

    @Bean
    public BankAccountService bankAccountService() {
        return new BankAccountService();
    }

    @Bean
    public CategoryService categoryService() {
        return new CategoryService();
    }

    @Bean
    public OperationService operationService(BankAccountService bankAccountService, CategoryService categoryService) {
        return new OperationService(bankAccountService, categoryService);
    }

    /*
    @Bean
    public FinanceFacade financeFacade(BankAccountService bankAccountService, CategoryService categoryService, OperationService operationService) {
        return new FinanceFacade(bankAccountService, categoryService, operationService);
    }
    */
    @Bean
    public CsvDataVisitor csvDataVisitor() {
        return new CsvDataVisitor();
    }

    @Bean
    public JsonDataVisitor jsonDataVisitor() {
        return new JsonDataVisitor();
    }

    @Bean
    public YamlDataVisitor yamlDataVisitor() {
        return new YamlDataVisitor();
    }

    @Bean
    public ApplicationService applicationService(FinanceFacade financeFacade, ConsoleInputService inputService, ConsoleOutputService outputService, ImportExportAction importExportAction) {
        return new ApplicationService(financeFacade, inputService, outputService, importExportAction); //Внедряем зависимости
    }

    @Bean
    public FinanceFacadeInterface financeFacadeProxy(FinanceFacade financeFacade) {
        return new FinanceFacadeProxy(financeFacade);
    }
}