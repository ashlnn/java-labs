public class SmartPhone {
    
}
package com.labs;

import java.util.Objects;

/**
 * Смартфон: телефон, який додатково має операційну систему та обсяг оперативної пам'яті.
 */
public class SmartPhone extends Phone {
    /** Мінімальний обсяг оперативної пам'яті, ГБ. */
    public static final int MIN_RAM = 1;
    /** Максимальний обсяг оперативної пам'яті, ГБ. */
    public static final int MAX_RAM = 64;

    private OperatingSystem operatingSystem;
    private int ramGb;

    /**
     * Створює смартфон.
     *
     * @param brand           бренд
     * @param model           модель
     * @param year            рік випуску
     * @param memoryGb        обсяг пам'яті, ГБ
     * @param price           ціна, грн
     * @param color           колір
     * @param screenSize      діагональ екрана, дюйми
     * @param operatingSystem операційна система
     * @param ramGb           обсяг оперативної пам'яті, ГБ
     * @throws IllegalArgumentException якщо хоча б один параметр некоректний
     */
    public SmartPhone(String brand, String model, int year, int memoryGb, double price,
                      PhoneColor color, double screenSize,
                      OperatingSystem operatingSystem, int ramGb) {
        super(brand, model, year, memoryGb, price, color, screenSize);
        setOperatingSystem(operatingSystem);
        setRamGb(ramGb);
    }

    /** @return операційна система */
    public OperatingSystem getOperatingSystem() {
        return operatingSystem;
    }

    /**
     * @param operatingSystem нова операційна система
     * @throws IllegalArgumentException якщо система null
     */
    public final void setOperatingSystem(OperatingSystem operatingSystem) {
        if (operatingSystem == null) {
            throw new IllegalArgumentException("Операційна система не може бути null");
        }
        this.operatingSystem = operatingSystem;
    }

    /** @return обсяг оперативної пам'яті, ГБ */
    public int getRamGb() {
        return ramGb;
    }

    /**
     * @param ramGb новий обсяг оперативної пам'яті, ГБ
     * @throws IllegalArgumentException якщо значення поза межами
     */
    public final void setRamGb(int ramGb) {
        if (ramGb < MIN_RAM || ramGb > MAX_RAM) {
            throw new IllegalArgumentException(
                    "Оперативна пам'ять має бути від " + MIN_RAM + " до " + MAX_RAM + " ГБ");
        }
        this.ramGb = ramGb;
    }

    /** @return назва типу: Smartphone */
    @Override
    public String getType() {
        return "Smartphone";
    }

    /** @return текстове подання смартфона разом із додатковими полями */
    @Override
    public String toString() {
        return "SmartPhone{" + fieldsToString()
                + ", operatingSystem=" + operatingSystem + ", ramGb=" + ramGb + "}";
    }

    /**
     * Порівнює смартфони за всіма полями, включно з успадкованими.
     *
     * @param o об'єкт для порівняння
     * @return true, якщо всі поля однакові
     */
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        SmartPhone other = (SmartPhone) o;
        return ramGb == other.ramGb && operatingSystem == other.operatingSystem;
    }

    /** @return хеш-код, узгоджений з equals() */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), operatingSystem, ramGb);
    }
}