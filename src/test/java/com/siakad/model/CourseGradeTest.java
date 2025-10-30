package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseGradeTest {

    @Test
    void testDefaultConstructorAndSetters() {
        CourseGrade grade = new CourseGrade();
        grade.setCourseCode("IF301");
        grade.setCredits(3);
        grade.setGradePoint(4.0);

        assertEquals("IF301", grade.getCourseCode());
        assertEquals(3, grade.getCredits());
        assertEquals(4.0, grade.getGradePoint());
    }

    @Test
    void testFullConstructor() {
        CourseGrade grade = new CourseGrade("IF401", 2, 3.5);
        assertEquals("IF401", grade.getCourseCode());
        assertEquals(2, grade.getCredits());
        assertEquals(3.5, grade.getGradePoint());
    }
}
