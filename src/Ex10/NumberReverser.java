package Ex10;

/**
 * Класс для разворота числа с использованием рекурсии
 */
public class NumberReverser {

    /**
     * Рекурсивно разворачивает число
     * @param n исходное число (положительное, без нулей)
     * @return число с цифрами в обратном порядке
     */
    public static int reverseNumber(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Число должно быть положительным");
        }
        if (n == 0) {
            return 0;
        }
        return reverseRecursive(n, 0);
    }

    /**
     * Вспомогательная рекурсивная функция для разворота
     * @param remaining оставшаяся часть числа для обработки
     * @param reversed накопленный развернутый результат
     * @return развернутое число
     */
    private static int reverseRecursive(int remaining, int reversed) {
        // Базовый случай: когда обработали все цифры
        if (remaining == 0) {
            return reversed;
        }

        // Извлекаем последнюю цифру
        int lastDigit = remaining % 10;

        // Проверяем на ноль в цифрах
        if (lastDigit == 0) {
            throw new IllegalArgumentException("Число не должно содержать нулей");
        }

        // Добавляем цифру к результату и продолжаем рекурсию
        return reverseRecursive(remaining / 10, reversed * 10 + lastDigit);
    }

    /**
     * Альтернативная реализация без вспомогательного параметра
     * @param n исходное число
     * @return развернутое число
     */
    public static int reverseNumberAlternative(int n) {
        if (n < 10) {
            return n;
        }

        int lastDigit = n % 10;
        if (lastDigit == 0) {
            throw new IllegalArgumentException("Число не должно содержать нулей");
        }

        int remaining = n / 10;
        int reversedRemaining = reverseNumberAlternative(remaining);

        // Вычисляем количество цифр в оставшейся части
        int digitCount = countDigits(remaining);

        return lastDigit * (int)Math.pow(10, digitCount) + reversedRemaining;
    }

    /**
     * Подсчитывает количество цифр в числе (рекурсивно)
     * @param n число
     * @return количество цифр
     */
    private static int countDigits(int n) {
        if (n < 10) {
            return 1;
        }
        return 1 + countDigits(n / 10);
    }
}