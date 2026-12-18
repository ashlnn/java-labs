package com.labs;

import java.util.Objects;

/**
 * Кнопковий телефон: телефон, який додатково має кількість кнопок і час роботи від батареї.
 */
public class KeypadPhone extends Phone {
    /** Мінімальна кількість кнопок. */
    public static final int MIN_KEYS = 12;
    /** Максимальна кількість кнопок. */
    public static final int MAX_KEYS = 50;
    /** Мінімальний час роботи від батареї, діб. */
    public static final int MIN_BATTERY_DAYS = 1;
    /** Максимальний час роботи від батареї, діб. */
    public static final int MAX_BATTERY_DAYS = 60;

    private int keysCount;
    private int batteryDays;

    /**
     * Створює кнопковий телефон.
     *
     * @param brand       бренд
     * @param model       модель
     * @param year        рік випуску
     * @param memoryGb    обсяг пам'яті, ГБ
     * @param price       ціна, грн
     * @param color       колір
     * @param screenSize  діагональ екрана, дюйми
     * @param keysCount   кількість кнопок
     * @param batteryDays час роботи від батареї, діб
     * @throws IllegalArgumentException якщо хоча б один параметр некоректний
     */
    public KeypadPhone(String brand, String model, int year, int memoryGb, double price,
                       PhoneColor color, double screenSize, int keysCount, int batteryDays) {
        super(brand, model, year, memoryGb, price, color, screenSize);
        setKeysCount(keysCount);
        setBatteryDays(batteryDays);
    }

    /** @return кількість кнопок */
    public int getKeysCount() {
        return keysCount;
    }

    /**
     * @param keysCount нова кількість кнопок
     * @throws IllegalArgumentException якщо значення поза межами
     */
    public final void setKeysCount(int keysCount) {
        if (keysCount < MIN_KEYS || keysCount > MAX_KEYS) {
            throw new IllegalArgumentException(
                    "Кількість кнопок має бути від " + MIN_KEYS + " до " + MAX_KEYS);
        }
        this.keysCount = keysCount;
    }

    /** @return час роботи від батареї, діб */
    public int getBatteryDays() {
        return batteryDays;
    }

    /**
     * @param batteryDays новий час роботи від батареї, діб
     * @throws IllegalArgumentException якщо значення поза межами
     */
    public final void setBatteryDays(int batteryDays) {
        if (batteryDays < MIN_BATTERY_DAYS || batteryDays > MAX_BATTERY_DAYS) {
            throw new IllegalArgumentException("Час роботи має бути від " + MIN_BATTERY_DAYS
                    + " до " + MAX_BATTERY_DAYS + " діб");
        }
        this.batteryDays = batteryDays;
    }

    /** @return назва типу: Keypad phone */
    @Override
    public String getType() {
        return "Keypad phone";
    }

    /** @return текстове подання кнопкового телефону разом із додатковими полями */
    @Override
    public String toString() {
        return "KeypadPhone{" + fieldsToString()
                + ", keysCount=" + keysCount + ", batteryDays=" + batteryDays + "}";
    }

    /**
     * Порівнює кнопкові телефони за всіма полями, включно з успадкованими.
     *
     * @param o об'єкт для порівняння
     * @return true, якщо всі поля однакові
     */
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        KeypadPhone other = (KeypadPhone) o;
        return keysCount == other.keysCount && batteryDays == other.batteryDays;
    }

    /** @return хеш-код, узгоджений з equals() */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), keysCount, batteryDays);
    }
}