import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    public void testAddition() {
        assertEquals(30, calc.add(10, 20));
    }

    @Test
    public void testSubtraction() {
        assertEquals(20, calc.subtract(40, 20));
    }

    @Test
    public void testMultiplication() {
        assertEquals(20, calc.multiply(5, 4));
    }
}
