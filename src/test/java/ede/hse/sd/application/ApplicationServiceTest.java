package ede.hse.sd.application;

import ede.hse.sd.application.action.*;
import ede.hse.sd.facade.FinanceFacadeInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.Mockito.*;

class ApplicationServiceTest {

    private ApplicationService applicationService;

    @Mock
    private FinanceFacadeInterface financeFacade;

    @Mock
    private ConsoleInputService inputService;

    @Mock
    private ConsoleOutputService outputService;

    @Mock
    private ImportExportAction importExportAction;



    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        applicationService = new ApplicationService(financeFacade, inputService, outputService, importExportAction);
    }

    @Test
    void run_ValidAction() {
        when(inputService.readInt("")).thenReturn(1, 0);

        applicationService.run();

        verify(outputService, atLeastOnce()).printMenu();
        verify(inputService, atLeastOnce()).readInt("");
        verify(outputService).printMessage("Exiting...");
        //verify(actions.get(1)).execute();
    }
    @Test
    void run_exitImmidiately(){
        when(inputService.readInt("")).thenReturn(0);
        applicationService.run();
        verify(outputService).printMenu();
        verify(inputService, atLeastOnce()).readInt("");
        verify(outputService).printMessage("Exiting...");
    }

    @Test
    void run_InvalidAction() {
        when(inputService.readInt("")).thenReturn(99, 0);

        applicationService.run();

        verify(outputService, atLeastOnce()).printMenu();
        verify(inputService, atLeastOnce()).readInt("");
        verify(outputService).printMessage("Invalid choice. Please try again.");
        verify(outputService).printMessage("Exiting...");
    }
}