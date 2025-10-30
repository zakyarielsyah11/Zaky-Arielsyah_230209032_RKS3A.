package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrerequisiteNotMetExceptionTest {

    @Test
    void testConstructorWithMessage() {
        PrerequisiteNotMetException ex = new PrerequisiteNotMetException("Prerequisite not met");
        assertEquals("Prerequisite not met", ex.getMessage());
        assertNull(ex.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Missing dependency");
        PrerequisiteNotMetException ex = new PrerequisiteNotMetException("Fail prereq", cause);
        assertEquals("Fail prereq", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}
