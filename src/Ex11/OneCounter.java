package Ex11;

import java.util.Scanner;

/**
 * Класс для подсчета количества единиц в последовательности
 */
public class OneCounter {

    private static Scanner scanner = new Scanner(System.in);

    /**
     * Основной метод для запуска подсчета
     */
    public static void countOnes() {
        System.out.println("Введите последовательность чисел (два нуля подряд для завершения):");
        int count = countOnesRecursive(0, false);
        System.out.println("Количество единиц в последовательности: " + count);
    }

    /**
     * Рекурсивный метод для подсчета единиц
     * @param previousPrevious предыдущее предыдущее число
     * @param foundDoubleZero флаг, что найдены два нуля подряд
     * @return количество единиц
     */
    private static int countOnesRecursive(int previousPrevious, boolean foundDoubleZero) {
        // Если уже нашли два нуля подряд, игнорируем остальные числа
        if (foundDoubleZero) {
            return 0;
        }

        int currentNumber = scanner.nextInt();

        // Проверяем на два нуля подряд
        if (previousPrevious == 0 && currentNumber == 0) {
            return 0;
        }

        // Рекурсивно обрабатываем следующее число
        int onesInRest = countOnesRecursive(currentNumber, false);

        // Если текущее число 1, увеличиваем счетчик
        if (currentNumber == 1) {
            return 1 + onesInRest;
        } else {
            return onesInRest;
        }
    }

    /**
     * Альтернативная реализация с более простой логикой
     */
    public static void countOnesAlternative() {
        System.out.println("Введите последовательность чисел (два нуля подряд для завершения):");
        int count = countOnesAlternativeRecursive(false, 0);
        System.out.println("Количество единиц в последовательности: " + count);
    }

    private static int countOnesAlternativeRecursive(boolean stop, int previous) {
        if (stop) {
            return 0;
        }

        int current = scanner.nextInt();

        // Проверяем условие остановки (два нуля подряд)
        if (previous == 0 && current == 0) {
            return 0;
        }

        // Рекурсивный вызов для следующих чисел
        int restCount = countOnesAlternativeRecursive(false, current);

        // Подсчитываем текущее число если оно равно 1
        return (current == 1 ? 1 : 0) + restCount;
    }

    /**
     * Версия с обработкой ввода через Scanner в методе
     */
    public static int countOnesWithScanner() {
        Scanner localScanner = new Scanner(System.in);
        return countOnesWithScannerRecursive(localScanner, 0, false);
    }

    private static int countOnesWithScannerRecursive(Scanner sc, int prev, boolean stop) {
        if (stop || !sc.hasNextInt()) {
            return 0;
        }

        int current = sc.nextInt();

        if (prev == 0 && current == 0) {
            return 0;
        }

        int restCount = countOnesWithScannerRecursive(sc, current, false);

        return (current == 1 ? 1 : 0) + restCount;
    }
}