package UnitTests;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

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

    @Test
    void testNestedObject(){
        String json = """
            {"user":{"name":"Danil","address":{"city":"Moscow","zip":12345}},"active":true}
            """;
        assertTrue(isValidJson(json));
    }
    @Test
    void testArrayInsideObject(){
        String json = """
            {"skills":["Java","JUnit",42,null,true]}
            """;
        assertTrue(isValidJson(json));
    }
    @Test
    void testRootArray(){
        assertTrue(isValidJson("[1,2,3]"));
    }
    @ParameterizedTest
    @ValueSource(strings = {"{\"key\":}", "{\"key\":\"value\",}", "{'key':'value'}", "{\"key\":\"value\""})
    void testSyntaxErrors(String json){
        assertFalse(isValidJson(json));
    }
}
