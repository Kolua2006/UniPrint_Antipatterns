package ru.uniprint;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class PrintServiceBusinessTest {

    private PrintService service;

    @BeforeEach
    void setUp() {
        service = new PrintService();
        service.clearHistory();
    }

    private void assertOk(double expected, String result) {
        assertTrue(result.startsWith("OK:"), "expected OK:<amount> but was: " + result);
        assertEquals(expected, Double.parseDouble(result.substring(3)), 0.000001);
    }

    private void assertRejected(String result) {
        assertFalse(result.startsWith("OK"), "must NOT report success, was: " + result);
        assertTrue(reportOf(service).isEmpty(), "rejected order must not be saved");
    }

    private String reportOf(PrintService s) {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        PrintStream old = System.out;
        System.setOut(new PrintStream(buf));
        try {
            s.printReport();
        } finally {
            System.setOut(old);
        }
        return buf.toString();
    }

    @Test void s01_bwStaff()            { assertOk(50.0,  service.submit("BW", 10, "STAFF", false, false)); }
    @Test void s02_bwStudent()          { assertOk(45.0,  service.submit("BW", 10, "STUDENT", false, false)); }
    @Test void s03_colorStaff()         { assertOk(150.0, service.submit("COLOR", 10, "STAFF", false, false)); }
    @Test void s04_colorStudentUrgent() { assertOk(235.0, service.submit("COLOR", 10, "STUDENT", true, false)); }
    @Test void s05_colorStaffDelivery() { assertOk(350.0, service.submit("COLOR", 10, "STAFF", false, true)); }

    @Test void s06_zeroPagesRejected()      { assertRejected(service.submit("BW", 0, "STAFF", false, false)); }
    @Test void s07_negativePagesRejected()  { assertRejected(service.submit("BW", -10, "STAFF", false, false)); }
    @Test void s08_tooManyPagesRejected()   { assertRejected(service.submit("BW", 501, "STAFF", false, false)); }
    @Test void s09_unknownTypeRejected()    { assertRejected(service.submit("PHOTO", 10, "STAFF", false, false)); }
    @Test void s10_unknownCustomerRejected(){ assertRejected(service.submit("BW", 10, "OTHER", false, false)); }
    @Test void s11_nullTypeRejected()       { assertRejected(service.submit(null, 10, "STAFF", false, false)); }

    @Test void boundaryOnePage()          { assertOk(5.0,    service.submit("BW", 1, "STAFF", false, false)); }
    @Test void boundaryFiveHundredPages() { assertOk(2500.0, service.submit("BW", 500, "STAFF", false, false)); }

    @Test void urgentAndDeliveryStudent() {
        assertOk(435.0, service.submit("COLOR", 10, "STUDENT", true, true));
    }

    @Test void independentInstancesHaveNoSharedState() {
        PrintService a = new PrintService();
        PrintService b = new PrintService();
        a.clearHistory();
        b.clearHistory();
        a.submit("BW", 10, "STAFF", false, false);
        assertTrue(reportOf(b).isEmpty(), "second instance must not see first instance orders");
    }
}


