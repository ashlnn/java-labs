package com.labs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Автотести класу {@link KeypadPhone}.
 */
class KeypadPhoneTest {
    private KeypadPhone keypad;

    /** Перед кожним тестом створює коректний кнопковий телефон. */
    @BeforeEach
    void setUp() {
        keypad = new KeypadPhone("Nokia", "110", 2023, 1, 999.0,
                PhoneColor.BLACK, 1.8, 21, 30);
    }

    /** Конструктор відхиляє некоректну кількість кнопок. */
    @Test
    void constructorThrowsWhenKeysCountIsOutOfRange() {
        assertThrows(IllegalArgumentException.class,
                () -> new KeypadPhone("Nokia", "110", 2023, 1, 999.0,
                        PhoneColor.BLACK, 1.8, 5, 30));
    }

    /** Конструктор відхиляє некоректний час роботи. */
    @Test
    void constructorThrowsWhenBatteryDaysIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> new KeypadPhone("Nokia", "110", 2023, 1, 999.0,
                        PhoneColor.BLACK, 1.8, 21, 0));
    }

    /** Конструктор перевіряє й поля базового класу. */
    @Test
    void constructorThrowsWhenBaseFieldIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> new KeypadPhone("", "110", 2023, 1, 999.0,
                        PhoneColor.BLACK, 1.8, 21, 30));
    }

    /** Після невдалого виклику сетера старе значення зберігається. */
    @Test
    void oldKeysCountIsKeptAfterFailedSetter() {
        assertThrows(IllegalArgumentException.class, () -> keypad.setKeysCount(100));
        assertEquals(21, keypad.getKeysCount());
    }

    /** Кнопковий телефон повертає свій тип і свій toString(). */
    @Test
    void typeAndToStringAreOverridden() {
        assertEquals("Keypad phone", keypad.getType());
        assertTrue(keypad.toString().startsWith("KeypadPhone{"));
        assertTrue(keypad.toString().contains("keysCount=21"));
    }

    /** equals() враховує додаткові поля. */
    @Test
    void equalsComparesExtraFields() {
        KeypadPhone same = new KeypadPhone("Nokia", "110", 2023, 1, 999.0,
                PhoneColor.BLACK, 1.8, 21, 30);
        assertEquals(keypad, same);
        assertEquals(keypad.hashCode(), same.hashCode());
        same.setBatteryDays(10);
        assertNotEquals(keypad, same);
    }

    /** Телефони різних типів не рівні. */
    @Test
    void differentTypesAreNotEqual() {
        Phone plain = new Phone("Nokia", "110", 2023, 1, 999.0, PhoneColor.BLACK, 1.8);
        assertNotEquals(plain, keypad);
    }
}