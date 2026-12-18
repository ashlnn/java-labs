package com.labs;

/**
 * Операційні системи смартфонів (фіксований набір значень).
 */
public enum OperatingSystem {
    /** Android. */
    ANDROID("Android"),
    /** iOS. */
    IOS("iOS"),
    /** HarmonyOS. */
    HARMONY_OS("HarmonyOS"),
    /** Інша система. */
    OTHER("Other");

    private final String displayName;

    /**
     * Створює значення перерахування.
     *
     * @param displayName назва для відображення
     */
    OperatingSystem(String displayName) {
        this.displayName = displayName;
    }

    /** @return назва системи для відображення */
    public String getDisplayName() {
        return displayName;
    }

    /** @return назва системи для відображення */
    @Override
    public String toString() {
        return displayName;
    }
}