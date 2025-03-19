package ede.hse.sd.export;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import ede.hse.sd.dto.DataDto;
import java.io.File;
import java.io.IOException;
import org.springframework.stereotype.Component;

@Component
public class YamlDataVisitor implements DataVisitor {
    @Override
    public void visit(DataDto data, String filePath) {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        try {
            mapper.writeValue(new File(filePath), data);
        } catch (IOException e) {
            throw new RuntimeException("Error writing YAML to file: " + filePath, e);
        }
    }
}