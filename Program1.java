
//Problem 1: Calculator that performs basic arithmetic operations
//Operations: Addition, Subtraction, Multiplication, Division

public class Program1 {

    // Calculator class to perform arithmetic operations

    static class Calculator {

        public double calculate(double a, double b, String operation) {
            // Using switch
            switch (operation.toLowerCase()) {
                case "add":
                case "addition":
                    return add(a, b);

                case "subtract":
                case "subtraction":
                    return subtract(a, b);

                case "multiply":
                case "multiplication":
                    return multiply(a, b);

                case "divide":
                case "division":
                    return divide(a, b);

                default:
                    throw new IllegalArgumentException("Invalid operation. Use: add, subtract, multiply, divide");
            }
        }

        private double add(double a, double b) {
            return a + b;
        }

        private double subtract(double a, double b) {
            return a - b;
        }

        private double multiply(double a, double b) {
            return a * b;
        }

        private double divide(double a, double b) {
            if (b == 0) {
                throw new ArithmeticException("Division by zero is not allowed");
            }
            return a / b;
        }
    }

    // Main method to test the calculator

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Test cases
        System.out.println("Testing Calculator:");
        System.out.println("5 + 3 = " + calc.calculate(5, 3, "add"));
        System.out.println("10 - 4 = " + calc.calculate(10, 4, "subtract"));
        System.out.println("6 * 7 = " + calc.calculate(6, 7, "multiply"));
        System.out.println("15 / 3 = " + calc.calculate(15, 3, "divide"));

        // Edge case test
        try {
            System.out.println("5 / 0 = " + calc.calculate(5, 0, "divide"));
        } catch (ArithmeticException e) {
            System.out.println("Properly caught division by zero: " + e.getMessage());
        }
    }
}