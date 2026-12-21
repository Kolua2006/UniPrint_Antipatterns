package ru.uniprint;

import java.math.BigDecimal;

public enum CustomerCategory {
    STAFF(BigDecimal.ZERO),
    STUDENT(new BigDecimal("0.10"));

    private final BigDecimal discount;

    CustomerCategory(BigDecimal discount) { this.discount = discount; }

    public BigDecimal discount() { return discount; }

    public static CustomerCategory parse(String raw) {
        if (raw == null) throw new IllegalArgumentException("customer is null");
        for (CustomerCategory c : values()) if (c.name().equals(raw)) return c;
        throw new IllegalArgumentException("unknown customer: " + raw);
    }
}


