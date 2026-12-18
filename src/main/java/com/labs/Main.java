package com.labs;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи з телефонами різних типів.
 * Усі об'єкти (Phone, SmartPhone, KeypadPhone) зберігаються в одному списку
 * ArrayList&lt;Phone&gt; і обробляються через посилання на базовий тип.
 */
public class Main {
    private static final Scanner SC = new Scanner(System.in);

    /**
     * Спільні дані, які вводяться для телефону будь-якого типу.
     */
    private static class PhoneData {
        private String brand;
        private String model;
        private int year;
        private int memory;
        private double price;
        private PhoneColor color;
        private double screen;
    }

    /**
     * Точка входу. Виводить шапку і показує меню.
     *
     * @param args не використовуються
     */
    public static void main(String[] args) {
        printHeader();

        ArrayList<Phone> phones = new ArrayList<>();
        phones.add(new Phone("Apple", "iPhone 15", 2023, 128, 36999.0, PhoneColor.BLACK, 6.1));
        phones.add(new SmartPhone("Samsung", "Galaxy S24", 2024, 256, 34999.0,
                PhoneColor.GRAY, 6.2, OperatingSystem.ANDROID, 8));
        phones.add(new KeypadPhone("Nokia", "110", 2023, 1, 999.0,
                PhoneColor.BLUE, 1.8, 21, 30));

        try {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt("Ваш вибір: ", 1, 6);
                switch (choice) {
                    case 1 -> createPhone(phones);
                    case 2 -> createSmartPhone(phones);
                    case 3 -> createKeypadPhone(phones);
                    case 4 -> printPhones(phones);
                    case 5 -> searchByColor(phones);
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
        System.out.println("1. Створити телефон");
        System.out.println("2. Створити смартфон");
        System.out.println("3. Створити кнопковий телефон");
        System.out.println("4. Вивести всі телефони");
        System.out.println("5. Пошук за кольором");
        System.out.println("6. Завершити роботу");
    }

    /**
     * Зчитує спільні для всіх телефонів дані з клавіатури.
     *
     * @return введені дані
     */
    private static PhoneData readPhoneData() {
        PhoneData data = new PhoneData();
        data.brand = readString("Бренд: ");
        data.model = readString("Модель: ");
        data.year = readInt("Рік випуску (2000-2030): ", Phone.MIN_YEAR, Phone.MAX_YEAR);
        data.memory = readInt("Пам'ять, ГБ (1-4096): ", Phone.MIN_MEMORY, Phone.MAX_MEMORY);
        data.price = readDouble("Ціна (0-1000000): ", 0, Phone.MAX_PRICE);
        data.color = readColor();
        data.screen = readDouble("Діагональ, дюйми (1-10): ", Phone.MIN_SCREEN, Phone.MAX_SCREEN);
        return data;
    }

    /**
     * Створює звичайний телефон і додає його до списку.
     *
     * @param phones список телефонів
     */
    private static void createPhone(ArrayList<Phone> phones) {
        PhoneData d = readPhoneData();
        try {
            phones.add(new Phone(d.brand, d.model, d.year, d.memory, d.price, d.color, d.screen));
            System.out.println("Телефон додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює смартфон і додає його до списку.
     *
     * @param phones список телефонів
     */
    private static void createSmartPhone(ArrayList<Phone> phones) {
        PhoneData d = readPhoneData();
        OperatingSystem os = readOperatingSystem();
        int ram = readInt("Оперативна пам'ять, ГБ (1-64): ", SmartPhone.MIN_RAM, SmartPhone.MAX_RAM);
        try {
            phones.add(new SmartPhone(d.brand, d.model, d.year, d.memory, d.price,
                    d.color, d.screen, os, ram));
            System.out.println("Смартфон додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює кнопковий телефон і додає його до списку.
     *
     * @param phones список телефонів
     */
    private static void createKeypadPhone(ArrayList<Phone> phones) {
        PhoneData d = readPhoneData();
        int keys = readInt("Кількість кнопок (12-50): ", KeypadPhone.MIN_KEYS, KeypadPhone.MAX_KEYS);
        int days = readInt("Робота від батареї, діб (1-60): ",
                KeypadPhone.MIN_BATTERY_DAYS, KeypadPhone.MAX_BATTERY_DAYS);
        try {
            phones.add(new KeypadPhone(d.brand, d.model, d.year, d.memory, d.price,
                    d.color, d.screen, keys, days));
            System.out.println("Кнопковий телефон додано.");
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
     * Виводить пронумерований список. Кожен елемент має тип Phone, але
     * getType() і toString() виконуються версії того класу, до якого
     * насправді належить об'єкт (поліморфізм).
     *
     * @param phones список телефонів
     */
    private static void printPhones(ArrayList<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            System.out.println((i + 1) + ". [" + phone.getType() + "] " + phone);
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
     * Показує список операційних систем і зчитує вибір за номером.
     *
     * @return обрана операційна система
     */
    private static OperatingSystem readOperatingSystem() {
        OperatingSystem[] systems = OperatingSystem.values();
        System.out.println("Операційна система:");
        for (int i = 0; i < systems.length; i++) {
            System.out.println((i + 1) + ". " + systems[i].getDisplayName());
        }
        int number = readInt("Оберіть номер системи: ", 1, systems.length);
        return systems[number - 1];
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