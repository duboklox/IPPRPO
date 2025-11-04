import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.print("Введите первое число: ");
        double a = sc.nextDouble();
        System.out.print("Введите второе число: ");
        double b = sc.nextDouble();

        System.out.println("Сложение: " + calc.add(a, b));
        System.out.println("Вычитание: " + calc.subtract(a, b));
        System.out.println("Умножение: " + calc.multiply(a, b));
        try {
            System.out.println("Деление: " + calc.divide(a, b));
        } catch (ArithmeticException e) {
            System.out.println("ошибка: " + e.getMessage());
        }
    }
}