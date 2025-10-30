package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseFullExceptionTest {

    @Test
    void testConstructorWithMessage() {
        CourseFullException ex = new CourseFullException("Course is full");
        assertEquals("Course is full", ex.getMessage());
        assertNull(ex.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Root cause");
        CourseFullException ex = new CourseFullException("Course is full", cause);
        assertEquals("Course is full", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}
