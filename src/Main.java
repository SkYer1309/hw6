//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("\nЗадача 1");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\nЗадача 2");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println("\nЗадача 3");
        for (int i = 0; i < 17; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println("\nЗадача 4");
        for (int i = 10; i >= -10; i--) {
            System.out.print(i + " ");
        }
        System.out.println("\nЗадача 5");
        int yearOne = 1904;
        int yearTwo = 2096;
        for (int i = yearOne; i <= yearTwo; i += 4) {
            System.out.println(i + " год является високосным");
        }
        System.out.println("Задача 6");
        for (int i = 7; i <= 98; i += 7) {
            System.out.print(i + " ");
        }
        System.out.println("\nЗадача 7");
        for (int i = 1; i <= 512; i *= 2) {
            System.out.print(i + " ");
        }
        System.out.println("\nЗадача 8");
        int savings = 0;
        for (int i = 1; i <= 12; i++) {
            savings = savings + 29000;
            System.out.println("Месяц " + i + ", сумма накоплений равна: " + savings);
        }
        System.out.println("\nЗадача 9");
        int savings2 = 0;
        for (int i = 1; i <= 12; i++) {
            savings2 = savings2 + 29000;
            savings2 = savings2 + savings2 / 100;
            System.out.println("Месяц " + i + ", сумма накоплений равна: " + savings2);
        }
        System.out.println("\nЗадача 10");
        for (int i = 1; i <= 10; i++) {
            int proizv = i * 2;
            System.out.println("2 * " + i + " = " + proizv);
        }
    }
}