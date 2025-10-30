package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentExceptionTest {

    @Test
    void testConstructorWithMessage() {
        EnrollmentException ex = new EnrollmentException("Enrollment failed");
        assertEquals("Enrollment failed", ex.getMessage());
        assertNull(ex.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Database error");
        EnrollmentException ex = new EnrollmentException("Enroll error", cause);
        assertEquals("Enroll error", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}
