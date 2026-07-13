import org.example.Calculator;
import org.junit.Test;

import static org.junit.Assert.*;

public class CalculatorTest {
    @Test
    public void addTest(){
        Calculator calculator = new Calculator();

        assertEquals(5,calculator.add(2,3));
        assertEquals(7,calculator.add(2,5));

        assertNotEquals(3,5);

        assertTrue(5>3);

        assertFalse(5>7);

        assertArrayEquals(new int[]{1,2,3,4,5},new int[]{1,2,3,4,5});

        assertNull(null);

        assertNotNull(calculator);

        assertNotSame(new int[]{1,2,3,4,5},new int[]{1,2,3,4,5});

        assertSame(calculator,calculator);
    }
}
