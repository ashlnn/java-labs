package com.labs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Автотести валідації та винятків класу {@link Phone}.
 */
class PhoneTest {
    private Phone phone;

    /** Перед кожним тестом створює новий коректний телефон. */
    @BeforeEach
    void setUp() {
        phone = new Phone("Apple", "iPhone 15", 2023, 128, 36999.0, PhoneColor.BLACK, 6.1);
    }

    /** Конструктор відхиляє порожній бренд. */
    @Test
    void constructorThrowsWhenBrandIsEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("  ", "12", 2024, 256, 29999.0, PhoneColor.BLACK, 6.7));
    }

    /** Конструктор відхиляє рік поза межами. */
    @Test
    void constructorThrowsWhenYearIsOutOfRange() {
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("OnePlus", "12", 1500, 256, 29999.0, PhoneColor.BLACK, 6.7));
    }

    /** Сетер відхиляє від'ємну ціну. */
    @Test
    void setPriceThrowsWhenNegative() {
        assertThrows(IllegalArgumentException.class, () -> phone.setPrice(-1));
    }

    /** Сетер відхиляє null замість кольору. */
    @Test
    void setColorThrowsWhenNull() {
        assertThrows(IllegalArgumentException.class, () -> phone.setColor(null));
    }

    /** Сетер відхиляє NaN. */
    @Test
    void setScreenSizeThrowsWhenNaN() {
        assertThrows(IllegalArgumentException.class, () -> phone.setScreenSize(Double.NaN));
    }

    /** Після невдалого виклику сетера старе значення зберігається. */
    @Test
    void oldValueIsKeptAfterFailedSetter() {
        assertThrows(IllegalArgumentException.class, () -> phone.setMemoryGb(0));
        assertEquals(128, phone.getMemoryGb());
    }

    /** Копія дорівнює оригіналу, але є окремим об'єктом. */
    @Test
    void copyEqualsOriginalButIsDifferentObject() {
        Phone copy = new Phone(phone);
        assertEquals(phone, copy);
        assertNotSame(phone, copy);
    }

    /** Зміна копії не змінює оригінал. */
    @Test
    void changingCopyDoesNotChangeOriginal() {
        Phone copy = new Phone(phone);
        copy.setPrice(1.0);
        assertNotEquals(phone, copy);
        assertEquals(36999.0, phone.getPrice());
    }

    /** Копіювання null кидає виняток. */
    @Test
    void copyConstructorThrowsWhenNull() {
        assertThrows(IllegalArgumentException.class, () -> new Phone((Phone) null));
    }

    /** Лічильник збільшується при створенні телефону. */
    @Test
    void counterGrowsWhenPhoneIsCreated() {
        int before = Phone.getCount();
        new Phone("Google", "Pixel 8", 2023, 128, 25999.0, PhoneColor.BLACK, 6.2);
        assertEquals(before + 1, Phone.getCount());
    }

    /** Лічильник збільшується при копіюванні. */
    @Test
    void counterGrowsWhenPhoneIsCopied() {
        int before = Phone.getCount();
        new Phone(phone);
        assertEquals(before + 1, Phone.getCount());
    }

    /** Лічильник не змінюється, якщо конструктор кинув виняток. */
    @Test
    void counterIsNotChangedWhenConstructorFails() {
        int before = Phone.getCount();
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("", "X", 2024, 128, 1.0, PhoneColor.BLACK, 6.0));
        assertEquals(before, Phone.getCount());
    }
}