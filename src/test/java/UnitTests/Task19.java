package UnitTests;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task19 {
    public boolean isValidJson(String json) {
        try {
            new ObjectMapper().readTree(json);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    @Test
    void testValidJSON(){
        String json = """
                {"key":"value"}
                """;
        assertTrue(isValidJson(json));
    }
    @Test
    void testInvalidJSON(){
        String json = "invalid json";
        assertFalse(isValidJson(json));
    }
    @Test
    void testNull(){
        assertFalse(isValidJson(null));
    }
}
