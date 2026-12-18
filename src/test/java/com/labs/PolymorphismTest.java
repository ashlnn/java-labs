package com.labs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Автотести поліморфізму: об'єкти різних типів в одному списку {@code ArrayList<Phone>}.
 */
class PolymorphismTest {
    private ArrayList<Phone> phones;

    /** Перед кожним тестом створює список із трьох різних типів. */
    @BeforeEach
    void setUp() {
        phones = new ArrayList<>();
        phones.add(new Phone("Apple", "iPhone 15", 2023, 128, 36999.0, PhoneColor.BLACK, 6.1));
        phones.add(new SmartPhone("Samsung", "Galaxy S24", 2024, 256, 34999.0,
                PhoneColor.GRAY, 6.2, OperatingSystem.ANDROID, 8));
        phones.add(new KeypadPhone("Nokia", "110", 2023, 1, 999.0,
                PhoneColor.BLUE, 1.8, 21, 30));
    }

    /** Один виклик getType() через базовий тип дає різні результати. */
    @Test
    void getTypeDependsOnRealClass() {
        assertEquals("Phone", phones.get(0).getType());
        assertEquals("Smartphone", phones.get(1).getType());
        assertEquals("Keypad phone", phones.get(2).getType());
    }

    /** Один виклик toString() через базовий тип дає різні результати. */
    @Test
    void toStringDependsOnRealClass() {
        assertTrue(phones.get(0).toString().startsWith("Phone{"));
        assertTrue(phones.get(1).toString().startsWith("SmartPhone{"));
        assertTrue(phones.get(2).toString().startsWith("KeypadPhone{"));
    }
}