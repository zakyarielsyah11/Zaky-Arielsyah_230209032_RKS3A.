package com.siakad.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentTest {

    @Test
    void testDefaultConstructorAndSetters() {
        Enrollment e = new Enrollment();
        LocalDateTime now = LocalDateTime.now();

        e.setEnrollmentId("ENR001");
        e.setStudentId("S001");
        e.setCourseCode("IF201");
        e.setEnrollmentDate(now);
        e.setStatus("PENDING");

        assertEquals("ENR001", e.getEnrollmentId());
        assertEquals("S001", e.getStudentId());
        assertEquals("IF201", e.getCourseCode());
        assertEquals(now, e.getEnrollmentDate());
        assertEquals("PENDING", e.getStatus());
    }

    @Test
    void testFullConstructor() {
        LocalDateTime date = LocalDateTime.of(2025, 1, 10, 10, 30);
        Enrollment e = new Enrollment("ENR002", "S002", "IF301", date, "APPROVED");

        assertEquals("ENR002", e.getEnrollmentId());
        assertEquals("S002", e.getStudentId());
        assertEquals("IF301", e.getCourseCode());
        assertEquals(date, e.getEnrollmentDate());
        assertEquals("APPROVED", e.getStatus());
    }
}
