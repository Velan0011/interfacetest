package interfacetest;
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

public class CalculatorMain {
    public static void main(String[] args) {
        int a = 20;
        int b = 10;

        Calculator addition = (x, y) -> x + y;
        Calculator subtraction = (x, y) -> x - y;
        Calculator multiplication = (x, y) -> x * y;
        Calculator division = (x, y) -> y != 0 ? x / y : 0;

        System.out.println("Addition: " + addition.calculate(a, b));
        System.out.println("Subtraction: " + subtraction.calculate(a, b));
        System.out.println("Multiplication: " + multiplication.calculate(a, b));
        System.out.println("Division: " + division.calculate(a, b));
    }
}