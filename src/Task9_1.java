import java.util.Scanner;
import java.util.stream.LongStream;

public class Task9_1 {

    public static long getArithmeticProgressionSum(int a, int b) {
        return LongStream.range(Math.min(a, b), Math.max(a, b))
                .sum();
    }

    public static void main(String[] args) {
        System.out.println("Вычисление суммы для заданных чисел:");
        int fA = 10_000_000;
        int fdB = 1_000_000_000;
        long fResult = getArithmeticProgressionSum(fA, fdB);
        System.out.println("a = " + fA + ", b = " + fdB);
        System.out.println("Сумма: " + fResult);

        System.out.println("\n" + "=".repeat(50) + "\n");

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("Введите a и b:");

            System.out.print("a = ");
            int a = scanner.nextInt();

            System.out.print("b = ");
            int b = scanner.nextInt();

            long result = getArithmeticProgressionSum(a, b);

            if (a < b) {
                System.out.println("Сумма чисел от " + a + " до " + (b - 1) + ": " + result);
            } else if (a > b) {
                System.out.println("Сумма чисел от " + a + " до " + (b + 1) + ": " + result);
            } else {
                System.out.println("Диапазон пуст (a = b): " + result);
            }

        }
    }
}