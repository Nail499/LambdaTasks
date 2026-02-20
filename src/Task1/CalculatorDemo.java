package Task1;

public class CalculatorDemo {
    public static void main(String[] args) {
        MathOperation add = (a, b) -> a + b;
        MathOperation sub = (a, b) -> a - b;
        MathOperation multiply = (a, b) -> a * b;
        MathOperation divide = (a, b) -> a / b;
        System.out.println(add.operation(1, 4));
        System.out.println(sub.operation(3, 5));
        System.out.println(multiply.operation(4, 5));
        System.out.println(divide.operation(1, 2));

    }
}
