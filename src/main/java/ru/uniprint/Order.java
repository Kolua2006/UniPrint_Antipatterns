package ru.uniprint;

import java.math.BigDecimal;

public record Order(PrintType type, int pages, CustomerCategory customer,
                    boolean urgent, boolean delivery, BigDecimal total) {

    public String line() {
        return type + ";" + pages + ";" + customer + ";" + total.toPlainString();
    }
}



