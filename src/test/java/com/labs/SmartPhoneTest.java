package com.labs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Автотести класу {@link SmartPhone}.
 */
class SmartPhoneTest {
    private SmartPhone smart;

    /** Перед кожним тестом створює коректний смартфон. */
    @BeforeEach
    void setUp() {
        smart = new SmartPhone("Apple", "iPhone 15", 2023, 128, 36999.0,
                PhoneColor.BLACK, 6.1, OperatingSystem.IOS, 6);
    }

    /** Конструктор відхиляє некоректну оперативну пам'ять. */
    @Test
    void constructorThrowsWhenRamIsOutOfRange() {
        assertThrows(IllegalArgumentException.class,
                () -> new SmartPhone("Apple", "iPhone 15", 2023, 128, 36999.0,
                        PhoneColor.BLACK, 6.1, OperatingSystem.IOS, 0));
    }

    /** Конструктор перевіряє й поля базового класу. */
    @Test
    void constructorThrowsWhenBaseFieldIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> new SmartPhone("Apple", "iPhone 15", 1500, 128, 36999.0,
                        PhoneColor.BLACK, 6.1, OperatingSystem.IOS, 6));
    }

    /** Сетер відхиляє null замість операційної системи. */
    @Test
    void setOperatingSystemThrowsWhenNull() {
        assertThrows(IllegalArgumentException.class, () -> smart.setOperatingSystem(null));
    }

    /** Після невдалого виклику сетера старе значення зберігається. */
    @Test
    void oldRamIsKeptAfterFailedSetter() {
        assertThrows(IllegalArgumentException.class, () -> smart.setRamGb(1000));
        assertEquals(6, smart.getRamGb());
    }

    /** Смартфон повертає свій тип і свій toString(). */
    @Test
    void typeAndToStringAreOverridden() {
        assertEquals("Smartphone", smart.getType());
        assertTrue(smart.toString().startsWith("SmartPhone{"));
        assertTrue(smart.toString().contains("operatingSystem=iOS"));
    }

    /** equals() враховує додаткові поля. */
    @Test
    void equalsComparesExtraFields() {
        SmartPhone same = new SmartPhone("Apple", "iPhone 15", 2023, 128, 36999.0,
                PhoneColor.BLACK, 6.1, OperatingSystem.IOS, 6);
        assertEquals(smart, same);
        assertEquals(smart.hashCode(), same.hashCode());
        same.setRamGb(8);
        assertNotEquals(smart, same);
    }

    /** Смартфон можна використовувати як базовий Phone. */
    @Test
    void smartPhoneIsUsableAsPhone() {
        Phone asBase = smart;
        assertEquals(128, asBase.getMemoryGb());
        assertEquals("Smartphone", asBase.getType());
    }
}