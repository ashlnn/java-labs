package com.labs;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Phone> phones = new ArrayList<>();

        // 3 телефони задані в коді
        phones.add(new Phone("Apple", "iPhone 15", 2023, 128, 36999.0));
        phones.add(new Phone("Samsung", "Galaxy S24", 2024, 256, 34999.0));
        phones.add(new Phone("Xiaomi", "Redmi Note 13", 2024, 128, 9999.0));

        // 2 телефони вводяться з клавіатури
        for (int i = 1; i <= 2; i++) {
            System.out.println("\nВведення телефону #" + (i + 3));
            String brand = readString("Бренд: ");
            String model = readString("Модель: ");
            int year = readInt("Рік випуску (2000-2030): ", 2000, 2030);
            int memory = readInt("Памʼять, ГБ (1-4096): ", 1, 4096);
            double price = readDouble("Ціна: ");
            phones.add(new Phone(brand, model, year, memory, price));
        }

        System.out.println("\n=== Список телефонів ===");
        for (Phone p : phones) {
            System.out.println(p);
        }

        // Демонстрація equals і сеттера
        Phone first = phones.get(0);
        Phone copy = new Phone(first.getBrand(), first.getModel(),
                first.getYear(), first.getMemoryGb(), first.getPrice());
        System.out.println("\nfirst == copy: " + (first == copy));
        System.out.println("first.equals(copy): " + first.equals(copy));
        copy.setPrice(copy.getPrice() + 1000);
        System.out.println("Після setPrice, first.equals(copy): " + first.equals(copy));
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
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(SC.nextLine().trim());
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
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(SC.nextLine().trim().replace(',', '.'));
                if (Double.isNaN(v) || Double.isInfinite(v) || v < 0) {
                    System.out.println("Ціна має бути невід'ємним числом.");
                } else {
                    return v;
                }
            } catch (NumberFormatException e) {
                System.out.println("Введіть число.");
            }
        }
    }
}