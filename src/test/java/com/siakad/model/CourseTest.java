package com.siakad.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void testDefaultConstructorAndAddPrerequisite() {
        Course course = new Course();
        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().isEmpty());

        // Test normal addPrerequisite
        course.addPrerequisite("IF101");
        assertEquals(1, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("IF101"));

        // 🔹 Uji kondisi prerequisites == null
        course.setPrerequisites(null);
        course.addPrerequisite("IF102");
        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("IF102"));
    }

    @Test
    void testFullConstructorAndGettersSetters() {
        Course course = new Course("IF201", "Pemrograman Lanjut", 3, 40, 25, "Dr. Zaky");

        assertEquals("IF201", course.getCourseCode());
        assertEquals("Pemrograman Lanjut", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(40, course.getCapacity());
        assertEquals(25, course.getEnrolledCount());
        assertEquals("Dr. Zaky", course.getLecturer());
        assertNotNull(course.getPrerequisites());

        // Test setter
        course.setCourseCode("IF202");
        course.setCourseName("Struktur Data");
        course.setCredits(4);
        course.setCapacity(50);
        course.setEnrolledCount(30);
        course.setLecturer("Budi");

        assertEquals("IF202", course.getCourseCode());
        assertEquals("Struktur Data", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(50, course.getCapacity());
        assertEquals(30, course.getEnrolledCount());
        assertEquals("Budi", course.getLecturer());
    }

    @Test
    void testSetPrerequisites() {
        Course course = new Course();
        List<String> pre = new ArrayList<>();
        pre.add("IF101");
        course.setPrerequisites(pre);
        assertEquals(1, course.getPrerequisites().size());
        assertEquals("IF101", course.getPrerequisites().get(0));
    }
}
