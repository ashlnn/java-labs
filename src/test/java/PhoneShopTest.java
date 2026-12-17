package com.labs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Автотести класу {@link PhoneShop}.
 */
class PhoneShopTest {
    private PhoneShop shop;
    private Phone black;
    private Phone blue;

    /** Перед кожним тестом створює магазин із двома телефонами. */
    @BeforeEach
    void setUp() {
        shop = new PhoneShop("Tech Store");
        black = new Phone("Apple", "iPhone 15", 2023, 128, 1000.0, PhoneColor.BLACK, 6.1);
        blue = new Phone("Xiaomi", "Redmi Note 13", 2024, 128, 200.0, PhoneColor.BLUE, 6.67);
        shop.addPhone(black);
        shop.addPhone(blue);
    }

    /** Назва обрізається від зайвих пробілів. */
    @Test
    void nameIsTrimmed() {
        assertEquals("Shop", new PhoneShop("  Shop  ").getName());
    }

    /** Порожня назва відхиляється. */
    @Test
    void constructorThrowsWhenNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new PhoneShop(" "));
    }

    /** Додавання null відхиляється. */
    @Test
    void addPhoneThrowsWhenNull() {
        assertThrows(IllegalArgumentException.class, () -> shop.addPhone(null));
    }

    /** Телефон додається до магазину. */
    @Test
    void addPhoneIncreasesSize() {
        assertEquals(2, shop.size());
        shop.addPhone(new Phone(black));
        assertEquals(3, shop.size());
    }

    /** Пошук повертає лише телефони заданого кольору. */
    @Test
    void findByColorReturnsOnlyMatchingPhones() {
        List<Phone> found = shop.findByColor(PhoneColor.BLUE);
        assertEquals(1, found.size());
        assertSame(blue, found.get(0));
    }

    /** Пошук за null відхиляється. */
    @Test
    void findByColorThrowsWhenNull() {
        assertThrows(IllegalArgumentException.class, () -> shop.findByColor(null));
    }

    /** Сумарна вартість обчислюється правильно. */
    @Test
    void totalPriceIsSumOfPrices() {
        assertEquals(1200.0, shop.getTotalPrice());
    }

    /** Зміна телефону поза магазином видна всередині (агрегація). */
    @Test
    void changesOutsideAreVisibleInsideShop() {
        black.setPrice(5.0);
        assertEquals(5.0, shop.getPhone(0).getPrice());
    }

    /** Некоректний індекс відхиляється. */
    @Test
    void getPhoneThrowsWhenIndexIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> shop.getPhone(5));
    }

    /** Список ззовні змінити не можна. */
    @Test
    void returnedListIsReadOnly() {
        assertThrows(UnsupportedOperationException.class,
                () -> shop.getPhones().add(black));
    }
}