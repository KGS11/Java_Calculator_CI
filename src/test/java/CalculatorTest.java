public class CalculatorTest {

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        // Addition test
        if (calc.add(10, 20) == 30) {
            System.out.println("Addition Test: PASSED");
        } else {
            System.out.println("Addition Test: FAILED");
            System.exit(1);
        }

        // Subtraction test
        if (calc.subtract(40, 20) == 20) {
            System.out.println("Subtraction Test: PASSED");
        } else {
            System.out.println("Subtraction Test: FAILED");
            System.exit(1);
        }

        // Multiplication test
        if (calc.multiply(5, 4) == 20) {
            System.out.println("Multiplication Test: PASSED");
        } else {
            System.out.println("Multiplication Test: FAILED");
            System.exit(1);
        }

        System.out.println("All tests passed successfully!");
    }
}
