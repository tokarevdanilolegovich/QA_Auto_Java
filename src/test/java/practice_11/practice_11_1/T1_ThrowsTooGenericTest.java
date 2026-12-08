package practice_11.practice_11_1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class T1_ThrowsTooGenericTest {
    static int parsePositive(String s) {
        int x = Integer.parseInt(s);
        if (x <= 0) {
            throw new IllegalArgumentException("must be positive");
        }
        return x;
    }

    @Test
    void test(){
        assertThrows(RuntimeException.class,() -> parsePositive("0"));
    }

}
