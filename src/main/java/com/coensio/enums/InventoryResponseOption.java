package com.coensio.enums;

/**
 * Radio button options for inventory questions
 */
public enum InventoryResponseOption {
    KESINLIKLE_KATILMIYORUM("Kesinlikle Katılmıyorum", 1),
    KATILMIYORUM("Katılmıyorum", 2),
    KARARSIZIM("Kararsızım", 3),
    KATILIYORUM("Katılıyorum", 4),
    KESINLIKLE_KATILIYORUM("Kesinlikle Katılıyorum", 5);

    private final String text;
    private final int value;

    InventoryResponseOption(String text, int value) {
        this.text = text;
        this.value = value;
    }

    public String getText() {
        return text;
    }

    public int getValue() {
        return value;
    }
}

