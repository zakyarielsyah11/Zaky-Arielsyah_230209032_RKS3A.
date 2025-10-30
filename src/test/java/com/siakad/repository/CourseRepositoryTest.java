package com.siakad.repository;

import com.siakad.model.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CourseRepositoryTest {

    private CourseRepository courseRepository;

    @BeforeEach
    public void setUp() {
        // Stub sederhana untuk simulasi repository
        courseRepository = new CourseRepository() {
            private Course course = new Course("IF101", "Pemrograman Dasar", 3, 40, 25, "Dr. Zaky");

            @Override
            public Course findByCourseCode(String courseCode) {
                return course.getCourseCode().equals(courseCode) ? course : null;
            }

            @Override
            public void update(Course course) {
                this.course = course;
            }

            @Override
            public boolean isPrerequisiteMet(String studentId, String courseCode) {
                return "S001".equals(studentId) && "IF101".equals(courseCode);
            }
        };
    }

    @Test
    public void testFindByCourseCode_Found() {
        Course result = courseRepository.findByCourseCode("IF101");
        assertNotNull(result);
        assertEquals("Pemrograman Dasar", result.getCourseName());
    }

    @Test
    public void testFindByCourseCode_NotFound() {
        Course result = courseRepository.findByCourseCode("IF999");
        assertNull(result);
    }

    @Test
    public void testUpdateCourse() {
        Course newCourse = new Course("IF101", "Pemrograman Lanjut", 4, 40, 30, "Dr. Ariel");
        courseRepository.update(newCourse);
        Course updated = courseRepository.findByCourseCode("IF101");
        assertEquals("Pemrograman Lanjut", updated.getCourseName());
    }

    @Test
    public void testPrerequisiteMet() {
        assertTrue(courseRepository.isPrerequisiteMet("S001", "IF101"));
        assertFalse(courseRepository.isPrerequisiteMet("S002", "IF101"));
    }
}
