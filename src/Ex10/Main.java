package Ex10;

import java.util.Scanner;

/**
 * Главный класс для демонстрации разворота числа
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Программа для разворота числа");
        System.out.println("=============================");

        try {
            System.out.print("Введите число (без нулей): ");
            int number = scanner.nextInt();

            if (number <= 0) {
                System.out.println("Ошибка: число должно быть положительным");
                return;
            }

            // Проверяем на наличие нулей
            if (String.valueOf(number).contains("0")) {
                System.out.println("Ошибка: число содержит нули");
                return;
            }

            int reversed1 = NumberReverser.reverseNumber(number);
            int reversed2 = NumberReverser.reverseNumberAlternative(number);

            System.out.println("\nИсходное число: " + number);
            System.out.println("Развернутое число (метод 1): " + reversed1);
            System.out.println("Развернутое число (метод 2): " + reversed2);

            // Демонстрация работы с Java 9 фичами
            demonstrateJava9Features(number, reversed1);

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Произошла ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void demonstrateJava9Features(int original, int reversed) {
        System.out.println("\nДемонстрация Java 9 features:");

        // Factory Methods for Immutable Collections
        var numberInfo = java.util.Map.of(
                "original", original,
                "reversed", reversed,
                "digitCount", String.valueOf(original).length()
        );
        System.out.println("Информация о числах: " + numberInfo);

        // Stream takeWhile
        var digits = java.util.stream.Stream.iterate(original, n -> n > 0, n -> n / 10)
                .map(n -> n % 10)
                .toList();
        System.out.println("Цифры исходного числа: " + digits);
    }
}