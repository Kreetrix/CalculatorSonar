import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    @Test
    public void testAdd() {
        assertEquals(16, Calculator.add(12, 4), 0.1);
    }

    @Test
    public void testSubtract() {
        assertEquals(-8, Calculator.subtract(-12, -4), 0.01);
    }

    @Test
    public void testMultiply() {
        assertEquals(24, Calculator.multiply(12, 2), 0.01);
    }

    @Test
    public void testDivide() {
        assertEquals(6, Calculator.divide(12, 2), 0.01);
    }
}
