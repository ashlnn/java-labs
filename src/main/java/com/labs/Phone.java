package com.labs;

import java.util.Objects;

/**
 * Телефон: бренд, модель, рік випуску, обсяг пам'яті, ціна, колір і діагональ екрана.
 * Є базовим класом для {@link SmartPhone} і {@link KeypadPhone}.
 */
public class Phone {
    /** Мінімальний рік випуску. */
    public static final int MIN_YEAR = 2000;
    /** Максимальний рік випуску. */
    public static final int MAX_YEAR = 2030;
    /** Мінімальний обсяг пам'яті, ГБ. */
    public static final int MIN_MEMORY = 1;
    /** Максимальний обсяг пам'яті, ГБ. */
    public static final int MAX_MEMORY = 4096;
    /** Максимальна ціна, грн. */
    public static final double MAX_PRICE = 1_000_000;
    /** Мінімальна діагональ екрана, дюйми. */
    public static final double MIN_SCREEN = 1.0;
    /** Максимальна діагональ екрана, дюйми. */
    public static final double MAX_SCREEN = 10.0;

    private String brand;
    private String model;
    private int year;
    private int memoryGb;
    private double price;
    private PhoneColor color;
    private double screenSize;

    /**
     * Створює телефон.
     *
     * @param brand      бренд
     * @param model      модель
     * @param year       рік випуску
     * @param memoryGb   обсяг пам'яті, ГБ
     * @param price      ціна, грн
     * @param color      колір
     * @param screenSize діагональ екрана, дюйми
     * @throws IllegalArgumentException якщо хоча б один параметр некоректний
     */
    public Phone(String brand, String model, int year, int memoryGb, double price,
                 PhoneColor color, double screenSize) {
        setBrand(brand);
        setModel(model);
        setYear(year);
        setMemoryGb(memoryGb);
        setPrice(price);
        setColor(color);
        setScreenSize(screenSize);
    }

    /**
     * Конструктор копіювання: створює новий телефон із такими самими значеннями полів.
     * Усі поля є незмінними типами (String, числа, enum), тому поверхневого
     * копіювання достатньо: зміна копії не впливає на оригінал.
     *
     * @param other телефон, який копіюють
     * @throws IllegalArgumentException якщо other дорівнює null
     */
    public Phone(Phone other) {
        if (other == null) {
            throw new IllegalArgumentException("Телефон для копіювання не може бути null");
        }
        this.brand = other.brand;
        this.model = other.model;
        this.year = other.year;
        this.memoryGb = other.memoryGb;
        this.price = other.price;
        this.color = other.color;
        this.screenSize = other.screenSize;
    }

    /** @return бренд */
    public String getBrand() {
        return brand;
    }

    /**
     * @param brand новий бренд
     * @throws IllegalArgumentException якщо бренд null або порожній
     */
    public final void setBrand(String brand) {
        this.brand = requireText(brand, "Бренд");
    }

    /** @return модель */
    public String getModel() {
        return model;
    }

    /**
     * @param model нова модель
     * @throws IllegalArgumentException якщо модель null або порожня
     */
    public final void setModel(String model) {
        this.model = requireText(model, "Модель");
    }

    /** @return рік випуску */
    public int getYear() {
        return year;
    }

    /**
     * @param year новий рік випуску
     * @throws IllegalArgumentException якщо рік поза допустимими межами
     */
    public final void setYear(int year) {
        if (year < MIN_YEAR || year > MAX_YEAR) {
            throw new IllegalArgumentException("Рік має бути від " + MIN_YEAR + " до " + MAX_YEAR);
        }
        this.year = year;
    }

    /** @return обсяг пам'яті, ГБ */
    public int getMemoryGb() {
        return memoryGb;
    }

    /**
     * @param memoryGb новий обсяг пам'яті, ГБ
     * @throws IllegalArgumentException якщо значення поза допустимими межами
     */
    public final void setMemoryGb(int memoryGb) {
        if (memoryGb < MIN_MEMORY || memoryGb > MAX_MEMORY) {
            throw new IllegalArgumentException(
                    "Пам'ять має бути від " + MIN_MEMORY + " до " + MAX_MEMORY + " ГБ");
        }
        this.memoryGb = memoryGb;
    }

    /** @return ціна, грн */
    public double getPrice() {
        return price;
    }

    /**
     * @param price нова ціна, грн
     * @throws IllegalArgumentException якщо ціна не є числом або поза межами
     */
    public final void setPrice(double price) {
        if (Double.isNaN(price) || price < 0 || price > MAX_PRICE) {
            throw new IllegalArgumentException("Ціна має бути від 0 до " + MAX_PRICE);
        }
        this.price = price;
    }

    /** @return колір */
    public PhoneColor getColor() {
        return color;
    }

    /**
     * @param color новий колір
     * @throws IllegalArgumentException якщо колір null
     */
    public final void setColor(PhoneColor color) {
        if (color == null) {
            throw new IllegalArgumentException("Колір не може бути null");
        }
        this.color = color;
    }

    /** @return діагональ екрана, дюйми */
    public double getScreenSize() {
        return screenSize;
    }

    /**
     * @param screenSize нова діагональ, дюйми
     * @throws IllegalArgumentException якщо значення не є числом або поза межами
     */
    public final void setScreenSize(double screenSize) {
        if (Double.isNaN(screenSize) || screenSize < MIN_SCREEN || screenSize > MAX_SCREEN) {
            throw new IllegalArgumentException(
                    "Діагональ має бути від " + MIN_SCREEN + " до " + MAX_SCREEN);
        }
        this.screenSize = screenSize;
    }

    /**
     * Перевіряє, що рядок не порожній.
     *
     * @param value значення
     * @param field назва поля для повідомлення
     * @return значення без пробілів по краях
     * @throws IllegalArgumentException якщо рядок null або порожній
     */
    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + ": рядок не може бути порожнім");
        }
        return value.trim();
    }

    /**
     * Повертає назву типу телефону. Похідні класи перевизначають цей метод.
     *
     * @return назва типу
     */
    public String getType() {
        return "Phone";
    }

    /**
     * Повертає текст із полями базового класу. Використовується в toString()
     * цього класу та похідних класів, щоб не дублювати код.
     *
     * @return поля телефону у вигляді тексту
     */
    protected String fieldsToString() {
        return "brand='" + brand + "', model='" + model + "', year=" + year
                + ", memoryGb=" + memoryGb + ", price=" + price
                + ", color='" + color + "', screenSize=" + screenSize;
    }

    /** @return текстове подання телефону */
    @Override
    public String toString() {
        return "Phone{" + fieldsToString() + "}";
    }

    /**
     * Порівнює телефони за значеннями всіх полів.
     *
     * @param o об'єкт для порівняння
     * @return true, якщо всі поля однакові
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return year == phone.year
                && memoryGb == phone.memoryGb
                && Double.compare(price, phone.price) == 0
                && Double.compare(screenSize, phone.screenSize) == 0
                && Objects.equals(brand, phone.brand)
                && Objects.equals(model, phone.model)
                && Objects.equals(color, phone.color);
    }

    /** @return хеш-код, узгоджений з equals() */
    @Override
    public int hashCode() {
        return Objects.hash(brand, model, year, memoryGb, price, color, screenSize);
    }
}