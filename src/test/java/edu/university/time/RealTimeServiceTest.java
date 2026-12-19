package edu.university.time;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class RealTimeServiceTest {

    @Test
    void returnsCurrentTime() {
        TimeService service = new RealTimeService();
        LocalDateTime before = LocalDateTime.now();
        LocalDateTime now = service.now();
        LocalDateTime after = LocalDateTime.now();

        assertNotNull(now);
        assertFalse(now.isBefore(before));
        assertFalse(now.isAfter(after));
    }
}
