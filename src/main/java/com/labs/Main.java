package com.labs;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи з магазином телефонів.
 */
public class Main {
    private static final Scanner SC = new Scanner(System.in);

    /**
     * Точка входу. Виводить шапку, демонструє лічильник і показує меню.
     *
     * @param args не використовуються
     */
    public static void main(String[] args) {
        printHeader();
        demonstrateStaticCounter();

        PhoneShop shop = new PhoneShop("Tech Store");
        shop.addPhone(new Phone("Apple", "iPhone 15", 2023, 128, 36999.0, PhoneColor.BLACK, 6.1));
        shop.addPhone(new Phone("Samsung", "Galaxy S24", 2024, 256, 34999.0, PhoneColor.GRAY, 6.2));
        shop.addPhone(new Phone("Xiaomi", "Redmi Note 13", 2024, 128, 9999.0, PhoneColor.BLUE, 6.67));

        try {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt("Ваш вибір: ", 1, 6);
                switch (choice) {
                    case 1 -> createPhone(shop);
                    case 2 -> printPhones(shop.getPhones());
                    case 3 -> copyPhone(shop);
                    case 4 -> searchByColor(shop);
                    case 5 -> printStatistics(shop);
                    default -> running = false;
                }
            }
            System.out.println("Роботу завершено.");
        } catch (NoSuchElementException e) {
            System.out.println("\nВведення закрито. Вихід з програми.");
        }
    }

    /** Виводить інформаційну шапку програми. */
    private static void printHeader() {
        System.out.println("==============================================");
        System.out.println("Сумський державний університет");
        System.out.println("Кафедра комп'ютерних наук");
        System.out.println("Практична робота №6");
        System.out.println("Дисципліна: ООП на мові Java");
        System.out.println("Тема: статичні члени, агрегація, enum");
        System.out.println("Виконав: Шевченко О. С., група ІН-41/1");
        System.out.println("Предметна область: телефони");
        System.out.println("==============================================");
    }

    /** Демонструє роботу статичного лічильника Phone.getCount(). */
    private static void demonstrateStaticCounter() {
        System.out.println("\n--- Демонстрація статичного лічильника ---");
        System.out.println("На початку створено: " + Phone.getCount());
        Phone first = new Phone("Google", "Pixel 8", 2023, 128, 25999.0, PhoneColor.BLACK, 6.2);
        new Phone("OnePlus", "12", 2024, 256, 29999.0, PhoneColor.GREEN, 6.82);
        System.out.println("Після створення двох телефонів: " + Phone.getCount());
        Phone copy = new Phone(first);
        System.out.println("Після копіювання: " + Phone.getCount()
                + " (копія дорівнює оригіналу: " + copy.equals(first) + ")");
        try {
            new Phone("", "X", 2024, 128, 1.0, PhoneColor.BLACK, 6.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
        System.out.println("Після невдалої спроби: " + Phone.getCount());
    }

    /** Виводить пункти меню. */
    private static void printMenu() {
        System.out.println("\n=== Меню ===");
        System.out.println("1. Створити новий телефон");
        System.out.println("2. Вивести всі телефони");
        System.out.println("3. Скопіювати телефон");
        System.out.println("4. Пошук за кольором");
        System.out.println("5. Статистика");
        System.out.println("6. Завершити роботу");
    }

    /**
     * Зчитує дані з клавіатури та додає новий телефон до магазину.
     *
     * @param shop магазин
     */
    private static void createPhone(PhoneShop shop) {
        String brand = readString("Бренд: ");
        String model = readString("Модель: ");
        int year = readInt("Рік випуску (2000-2030): ", Phone.MIN_YEAR, Phone.MAX_YEAR);
        int memory = readInt("Пам'ять, ГБ (1-4096): ", Phone.MIN_MEMORY, Phone.MAX_MEMORY);
        double price = readDouble("Ціна (0-1000000): ", 0, Phone.MAX_PRICE);
        PhoneColor color = readColor();
        double screen = readDouble("Діагональ, дюйми (1-10): ", Phone.MIN_SCREEN, Phone.MAX_SCREEN);

        try {
            shop.addPhone(new Phone(brand, model, year, memory, price, color, screen));
            System.out.println("Телефон додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Копіює телефон, обраний за номером, і додає копію до магазину.
     *
     * @param shop магазин
     */
    private static void copyPhone(PhoneShop shop) {
        if (shop.size() == 0) {
            System.out.println("Магазин порожній, копіювати нічого.");
            return;
        }
        printPhones(shop.getPhones());
        int number = readInt("Номер телефону для копіювання: ", 1, shop.size());
        shop.addPhone(new Phone(shop.getPhone(number - 1)));
        System.out.println("Копію додано.");
    }

    /**
     * Шукає телефони за кольором і виводить їх.
     *
     * @param shop магазин
     */
    private static void searchByColor(PhoneShop shop) {
        PhoneColor color = readColor();
        List<Phone> found = shop.findByColor(color);
        System.out.println("Знайдено: " + found.size());
        printPhones(found);
    }

    /**
     * Виводить статистику: кількість телефонів у магазині, вартість і лічильник.
     *
     * @param shop магазин
     */
    private static void printStatistics(PhoneShop shop) {
        System.out.println("\n=== Статистика ===");
        System.out.println("Магазин: " + shop.getName());
        System.out.println("Телефонів у магазині: " + shop.size());
        System.out.println("Загальна вартість: " + String.format("%.2f", shop.getTotalPrice()));
        System.out.println("Створено об'єктів Phone (Phone.getCount()): " + Phone.getCount());
    }

    /**
     * Виводить пронумерований список телефонів.
     *
     * @param phones список телефонів
     */
    private static void printPhones(List<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }
        for (int i = 0; i < phones.size(); i++) {
            System.out.println((i + 1) + ". " + phones.get(i));
        }
    }

    /**
     * Показує список кольорів і зчитує вибір за номером.
     *
     * @return обраний колір
     */
    private static PhoneColor readColor() {
        PhoneColor[] colors = PhoneColor.values();
        System.out.println("Колір:");
        for (int i = 0; i < colors.length; i++) {
            System.out.println((i + 1) + ". " + colors[i].getDisplayName());
        }
        int number = readInt("Оберіть номер кольору: ", 1, colors.length);
        return colors[number - 1];
    }

    /**
     * Зчитує непорожній рядок.
     *
     * @param prompt запрошення
     * @return введений рядок
     */
    private static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = SC.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("Рядок не може бути порожнім.");
        }
    }

    /**
     * Зчитує ціле число в заданих межах.
     *
     * @param prompt запрошення
     * @param min    мінімум
     * @param max    максимум
     * @return коректне число
     */
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            try {
                int v = Integer.parseInt(readString(prompt));
                if (v >= min && v <= max) {
                    return v;
                }
                System.out.println("Число має бути від " + min + " до " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Введіть ціле число.");
            }
        }
    }

    /**
     * Зчитує дійсне число в заданих межах (допускається кома).
     *
     * @param prompt запрошення
     * @param min    мінімум
     * @param max    максимум
     * @return коректне число
     */
    private static double readDouble(String prompt, double min, double max) {
        while (true) {
            try {
                double v = Double.parseDouble(readString(prompt).replace(',', '.'));
                if (v >= min && v <= max) {
                    return v;
                }
                System.out.println("Число має бути від " + min + " до " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Введіть число.");
            }
        }
    }
}