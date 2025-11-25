package Ex11;

/**
 * Главный класс для подсчета количества единиц
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Программа для подсчета количества единиц в последовательности");
        System.out.println("=============================================================");

        try {
            // Метод 1
            System.out.println("\n--- Метод 1 ---");
            OneCounter.countOnes();

            // Метод 2
            System.out.println("\n--- Метод 2 ---");
            OneCounter.countOnesAlternative();

            // Метод 3
            System.out.println("\n--- Метод 3 ---");
            int count = OneCounter.countOnesWithScanner();
            System.out.println("Количество единиц в последовательности: " + count);

        } catch (Exception e) {
            System.out.println("Произошла ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}