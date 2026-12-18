package com.labs;

/**
 * Можливі кольори телефону.
 */
public enum PhoneColor {
    /** Чорний. */
    BLACK("Black"),
    /** Білий. */
    WHITE("White"),
    /** Сірий. */
    GRAY("Gray"),
    /** Синій. */
    BLUE("Blue"),
    /** Зелений. */
    GREEN("Green"),
    /** Червоний. */
    RED("Red"),
    /** Золотий. */
    GOLD("Gold"),
    /** Інший колір. */
    OTHER("Other");

    private final String displayName;

    /**
     * Створює значення перерахування.
     *
     * @param displayName назва для відображення
     */
    PhoneColor(String displayName) {
        this.displayName = displayName;
    }

    /** @return назва кольору для відображення */
    public String getDisplayName() {
        return displayName;
    }

    /** @return назва кольору для відображення */
    @Override
    public String toString() {
        return displayName;
    }
}