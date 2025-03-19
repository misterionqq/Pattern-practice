package ede.hse.sd.export;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import ede.hse.sd.dto.DataDto;
import java.io.File;
import java.io.IOException;
import org.springframework.stereotype.Component;

@Component
public class JsonDataVisitor implements DataVisitor {
    @Override
    public void visit(DataDto data, String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule()); // Для поддержки LocalDate
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS); //Чтобы дата была строкой

        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), data);
        } catch (IOException e) {
            throw new RuntimeException("Error writing JSON to file: " + filePath, e);
        }
    }
}