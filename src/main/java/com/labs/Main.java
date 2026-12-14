package com.labs;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Phone> phones = new ArrayList<>();

        // 3 телефони задані в коді
        phones.add(new Phone("Apple", "iPhone 15", 2023, 128, 36999.0, "Black", 6.1));
        phones.add(new Phone("Samsung", "Galaxy S24", 2024, 256, 34999.0, "Gray", 6.2));
        phones.add(new Phone("Xiaomi", "Redmi Note 13", 2024, 128, 9999.0, "Blue", 6.67));

        // 2 телефони вводяться з клавіатури
        for (int i = 1; i <= 2; i++) {
            System.out.println("\nВведення телефону #" + (i + 3));
            String brand = readString("Бренд: ");
            String model = readString("Модель: ");
            int year = readInt("Рік випуску (2000-2030): ", 2000, 2030);
            int memory = readInt("Пам'ять, ГБ (1-4096): ", 1, 4096);
            double price = readDouble("Ціна: ");
            String color = readString("Колір: ");
            double screen = readDouble("Діагональ: ");
            phones.add(new Phone(brand, model, year, memory, price, color, screen));
        }

        System.out.println("\n=== Список телефонів ===");
        for (Phone p : phones) {
            System.out.println(p);
        }
    }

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

    private static double readDouble(String prompt) {
        while (true) {
            try {
                double v = Double.parseDouble(readString(prompt).replace(',', '.'));
                if (v >= 0 && !Double.isInfinite(v)) {
                    return v;
                }
                System.out.println("Число має бути невід'ємним.");
            } catch (NumberFormatException e) {
                System.out.println("Введіть число.");
            }
        }
    }
}