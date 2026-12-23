package ru.uniprint;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WideFormatTest {

    @Test
    void wideFormatCosts50PerPage() {
        PrintService s = new PrintService();
        String r = s.submit("WIDE", 10, "STAFF", false, false);
        assertTrue(r.startsWith("OK:"));
        assertEquals(500.0, Double.parseDouble(r.substring(3)), 0.000001);
    }

    @Test
    void wideFormatStudentDiscountOnPrintOnly() {
        PrintService s = new PrintService();
        String r = s.submit("WIDE", 10, "STUDENT", true, false);
        assertEquals(550.0, Double.parseDouble(r.substring(3)), 0.000001); // 500-50+100
    }
}

