package com.labs;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи зі списком телефонів.
 */
public class Main {
    private static final Scanner SC = new Scanner(System.in);

    /**
     * Точка входу. Виводить шапку і показує меню.
     *
     * @param args не використовуються
     */
    public static void main(String[] args) {
        printHeader();

        ArrayList<Phone> phones = new ArrayList<>();
        phones.add(new Phone("Apple", "iPhone 15", 2023, 128, 36999.0, PhoneColor.BLACK, 6.1));
        phones.add(new Phone("Samsung", "Galaxy S24", 2024, 256, 34999.0, PhoneColor.GRAY, 6.2));
        phones.add(new Phone("Xiaomi", "Redmi Note 13", 2024, 128, 9999.0, PhoneColor.BLUE, 6.67));

        try {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt("Ваш вибір: ", 1, 4);
                switch (choice) {
                    case 1 -> createPhone(phones);
                    case 2 -> printPhones(phones);
                    case 3 -> searchByColor(phones);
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
        System.out.println("Практична робота №7");
        System.out.println("Дисципліна: ООП на мові Java");
        System.out.println("Тема: наслідування, поліморфізм");
        System.out.println("Виконав: Шевченко О. С., група ІН-41/1");
        System.out.println("Предметна область: телефони");
        System.out.println("==============================================");
    }

    /** Виводить пункти меню. */
    private static void printMenu() {
        System.out.println("\n=== Меню ===");
        System.out.println("1. Створити новий телефон");
        System.out.println("2. Вивести всі телефони");
        System.out.println("3. Пошук за кольором");
        System.out.println("4. Завершити роботу");
    }

    /**
     * Зчитує дані з клавіатури та додає новий телефон до списку.
     *
     * @param phones список телефонів
     */
    private static void createPhone(ArrayList<Phone> phones) {
        String brand = readString("Бренд: ");
        String model = readString("Модель: ");
        int year = readInt("Рік випуску (2000-2030): ", Phone.MIN_YEAR, Phone.MAX_YEAR);
        int memory = readInt("Пам'ять, ГБ (1-4096): ", Phone.MIN_MEMORY, Phone.MAX_MEMORY);
        double price = readDouble("Ціна (0-1000000): ", 0, Phone.MAX_PRICE);
        PhoneColor color = readColor();
        double screen = readDouble("Діагональ, дюйми (1-10): ", Phone.MIN_SCREEN, Phone.MAX_SCREEN);

        try {
            phones.add(new Phone(brand, model, year, memory, price, color, screen));
            System.out.println("Телефон додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Шукає телефони за кольором і виводить їх.
     *
     * @param phones список телефонів
     */
    private static void searchByColor(ArrayList<Phone> phones) {
        PhoneColor color = readColor();
        ArrayList<Phone> found = new ArrayList<>();
        for (Phone phone : phones) {
            if (phone.getColor() == color) {
                found.add(phone);
            }
        }
        System.out.println("Знайдено: " + found.size());
        printPhones(found);
    }

    /**
     * Виводить пронумерований список телефонів.
     *
     * @param phones список телефонів
     */
    private static void printPhones(ArrayList<Phone> phones) {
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