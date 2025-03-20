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
import ede.hse.sd.service.BankAccountService;
import ede.hse.sd.service.CategoryService;
import ede.hse.sd.service.OperationService;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

class AppConfigTest {

    @Test
    void testConfiguration() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        assertNotNull(context.getBean(ConsoleInputService.class));
        assertNotNull(context.getBean(ConsoleOutputService.class));
        assertNotNull(context.getBean(BankAccountService.class));
        assertNotNull(context.getBean(CategoryService.class));
        assertNotNull(context.getBean(OperationService.class));
        assertNotNull(context.getBean(FinanceFacade.class));
        assertNotNull(context.getBean(FinanceFacadeInterface.class));
        assertNotNull(context.getBean(CsvDataVisitor.class));
        assertNotNull(context.getBean(JsonDataVisitor.class));
        assertNotNull(context.getBean(YamlDataVisitor.class));
        assertNotNull(context.getBean(ApplicationService.class));
        assertNotNull(context.getBean(ImportExportAction.class));

        context.close();
    }

    @Test
    void testOperationServiceDependencies() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        OperationService operationService = context.getBean(OperationService.class);

        try {
            java.lang.reflect.Field bankAccountServiceField = OperationService.class.getDeclaredField("bankAccountService");
            bankAccountServiceField.setAccessible(true);
            assertNotNull(bankAccountServiceField.get(operationService));

            java.lang.reflect.Field categoryServiceField = OperationService.class.getDeclaredField("categoryService");
            categoryServiceField.setAccessible(true);
            assertNotNull(categoryServiceField.get(operationService));


        } catch (NoSuchFieldException | IllegalAccessException e) {
            fail("Failed to access fields via reflection: " + e.getMessage());
        }
        context.close();
    }
    @Test
    void testApplicationServiceDependencies() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        ApplicationService applicationService = context.getBean(ApplicationService.class);

        try{
            java.lang.reflect.Field financeFacadeField = ApplicationService.class.getDeclaredField("financeFacade");
            financeFacadeField.setAccessible(true);
            assertNotNull(financeFacadeField.get(applicationService));

            java.lang.reflect.Field inputServiceField = ApplicationService.class.getDeclaredField("inputService");
            inputServiceField.setAccessible(true);
            assertNotNull(inputServiceField.get(applicationService));

            java.lang.reflect.Field outputServiceField = ApplicationService.class.getDeclaredField("outputService");
            outputServiceField.setAccessible(true);
            assertNotNull(outputServiceField.get(applicationService));

            java.lang.reflect.Field importExportActionField = ApplicationService.class.getDeclaredField("actions");
            importExportActionField.setAccessible(true);
            Object actionsMap = importExportActionField.get(applicationService);
            assertNotNull(actionsMap);
            assertTrue(actionsMap instanceof java.util.Map);
            assertFalse(((java.util.Map<?, ?>) actionsMap).isEmpty());

        } catch (NoSuchFieldException | IllegalAccessException e){
            fail("Failed to access fields via reflection: " + e.getMessage());
        }
        context.close();
    }
}