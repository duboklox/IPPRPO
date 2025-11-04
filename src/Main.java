import java.util.Scanner;

public class Main {

    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Введите число: ");
        int num = sc.nextInt();

        if (isEven(num)) {
            System.out.println(num + " — чётное");
        } else {
            System.out.println(num + " — нечётное");
        }

        sc.close();
    }
}