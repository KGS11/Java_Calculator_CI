public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Java Calculator Application");

        System.out.println("Addition: " + calc.add(10, 20));

        System.out.println("Subtraction: " + calc.subtract(40, 20));

        System.out.println("Multiplication: " + calc.multiply(5, 4));
    }
}
