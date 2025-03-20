package ede.hse.sd.application.action.dataImport;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import ede.hse.sd.application.ConsoleOutputService;
import ede.hse.sd.dto.DataDto;
import ede.hse.sd.facade.FinanceFacadeInterface;
import java.io.File;
import java.io.IOException;

public class YamlImporter extends DataImporter {
    private static final TypeReference<DataDto> DATA_DTO_TYPE = new TypeReference<DataDto>() {};
    public YamlImporter(FinanceFacadeInterface financeFacade, ConsoleOutputService outputService) {
        super(financeFacade, outputService);
    }

    @Override
    protected DataDto readData(String filePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper.readValue(new File(filePath), DATA_DTO_TYPE);
    }

    @Override
    protected void processData(DataDto data) {
        financeFacade.importBankAccounts(data.getBankAccounts());
        financeFacade.importCategories(data.getCategories());
        financeFacade.importOperations(data.getOperations());
    }
}
