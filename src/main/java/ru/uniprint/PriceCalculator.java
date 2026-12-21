package ru.uniprint;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class PriceCalculator {

    private static final BigDecimal URGENT_FEE = new BigDecimal("100");
    private static final BigDecimal DELIVERY_FEE = new BigDecimal("200");

    public BigDecimal total(PrintType type, int pages, CustomerCategory customer,
                            boolean urgent, boolean delivery) {
        BigDecimal base = BigDecimal.valueOf(type.ratePerPage())
                .multiply(BigDecimal.valueOf(pages));
        BigDecimal discount = base.multiply(customer.discount());
        BigDecimal total = base.subtract(discount);
        if (urgent)   total = total.add(URGENT_FEE);
        if (delivery) total = total.add(DELIVERY_FEE);
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}

