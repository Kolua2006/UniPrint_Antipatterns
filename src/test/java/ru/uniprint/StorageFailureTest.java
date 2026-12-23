package ru.uniprint;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

class StorageFailureTest {

    static final class FailingRepository implements OrderRepository {
        @Override public void save(Order order) { throw new IllegalStateException("storage down"); }
        @Override public List<Order> findAll()  { return List.of(); }
        @Override public void clear()           { }
    }

    @Test
    void storageFailureIsNotReportedAsSuccess() {
        PrintService service = new PrintService(new FailingRepository());
        assertThrows(IllegalStateException.class,
                () -> service.submit("BW", 10, "STAFF", false, false));
    }
}

