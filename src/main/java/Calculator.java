import java.util.Scanner;
import java.util.logging.Logger;

public class Calculator {
    private static final Logger log = Logger.getLogger(Calculator.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        log.info(() -> "Please enter the first value:");
        double first = scanner.nextDouble();

        log.info(() -> "Please enter the second value:");
        double second = scanner.nextDouble();

        String outputFormat = "Computed result: %.2f";

        double sum = add(first, second);
        log.info(() -> String.format(outputFormat, sum));

        double diff = subtract(first, second);
        log.info(() -> String.format(outputFormat, diff));

        double product = multiply(first, second);
        log.info(() -> String.format(outputFormat, product));

        double quotient = divide(first, second);
        log.info(() -> String.format(outputFormat, quotient));

        scanner.close();
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        return a / b;
    }
}