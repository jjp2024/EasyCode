
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Junit5Test {
    @Test
    void test() {
        assertEquals(2, 1 + 1);
        System.out.println("JUnit 5 正常");
    }
}
