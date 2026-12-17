package com.labs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Магазин телефонів. Агрегує об'єкти {@link Phone}: телефони створюються окремо
 * і передаються в магазин готовими, тому існують незалежно від нього.
 */
public class PhoneShop {
    private String name;
    private final List<Phone> phones = new ArrayList<>();

    /**
     * Створює порожній магазин.
     *
     * @param name назва магазину
     * @throws IllegalArgumentException якщо назва null або порожня
     */
    public PhoneShop(String name) {
        this.name = validateName(name);
    }

    /**
     * Перевіряє назву магазину.
     *
     * @param name назва
     * @return назва без пробілів по краях
     * @throws IllegalArgumentException якщо назва null або порожня
     */
    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва магазину не може бути порожньою");
        }
        return name.trim();
    }

    /** @return назва магазину */
    public String getName() {
        return name;
    }

    /**
     * @param name нова назва магазину
     * @throws IllegalArgumentException якщо назва null або порожня
     */
    public void setName(String name) {
        this.name = validateName(name);
    }

    /**
     * Додає телефон до магазину. Зберігається сам об'єкт, а не його копія.
     *
     * @param phone телефон
     * @throws IllegalArgumentException якщо phone дорівнює null
     */
    public void addPhone(Phone phone) {
        if (phone == null) {
            throw new IllegalArgumentException("Телефон не може бути null");
        }
        phones.add(phone);
    }

    /** @return кількість телефонів у магазині */
    public int size() {
        return phones.size();
    }

    /**
     * Повертає телефон за індексом.
     *
     * @param index індекс від 0
     * @return телефон
     * @throws IllegalArgumentException якщо індекс поза межами
     */
    public Phone getPhone(int index) {
        if (index < 0 || index >= phones.size()) {
            throw new IllegalArgumentException("Індекс поза межами: " + index);
        }
        return phones.get(index);
    }

    /** @return список телефонів лише для читання */
    public List<Phone> getPhones() {
        return Collections.unmodifiableList(phones);
    }

    /**
     * Шукає телефони заданого кольору.
     *
     * @param color колір
     * @return список знайдених телефонів (може бути порожнім)
     * @throws IllegalArgumentException якщо color дорівнює null
     */
    public List<Phone> findByColor(PhoneColor color) {
        if (color == null) {
            throw new IllegalArgumentException("Колір не може бути null");
        }
        List<Phone> result = new ArrayList<>();
        for (Phone phone : phones) {
            if (phone.getColor() == color) {
                result.add(phone);
            }
        }
        return result;
    }

    /** @return сумарна вартість усіх телефонів у магазині */
    public double getTotalPrice() {
        double total = 0;
        for (Phone phone : phones) {
            total += phone.getPrice();
        }
        return total;
    }
}