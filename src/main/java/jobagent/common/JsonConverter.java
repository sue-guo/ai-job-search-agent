package jobagent.common;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JsonConverter {

    private final ObjectMapper objectMapper;

    public JsonConverter(
            ObjectMapper objectMapper) {


        this.objectMapper =
                objectMapper;
    }

    public String toJson(
            List<String> values) {

        try {

            return objectMapper.writeValueAsString(
                    values
            );

        } catch (JsonProcessingException e) {

            throw new IllegalStateException(
                    "Failed to serialize JSON",
                    e
            );
        }
    }
}
