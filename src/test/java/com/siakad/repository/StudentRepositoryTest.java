package com.siakad.repository;

import com.siakad.model.Course;
import com.siakad.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StudentRepositoryTest {

    private StudentRepository studentRepository;

    @BeforeEach
    public void setUp() {
        // Stub sederhana untuk simulasi repository
        studentRepository = new StudentRepository() {
            private Student student = new Student("S001", "Zaky Arielsyah", "zaky@pnc.ac.id",
                    "Teknik Informatika", 3, 3.5, "ACTIVE");
            private List<Course> completed = Arrays.asList(
                    new Course("IF101", "Pemrograman Dasar", 3, 40, 30, "Dr. Zaky"),
                    new Course("IF102", "Struktur Data", 3, 40, 35, "Dr. Ariel")
            );

            @Override
            public Student findById(String studentId) {
                return "S001".equals(studentId) ? student : null;
            }

            @Override
            public void update(Student student) {
                this.student = student;
            }

            @Override
            public List<Course> getCompletedCourses(String studentId) {
                return "S001".equals(studentId) ? completed : null;
            }
        };
    }

    @Test
    public void testFindById_Found() {
        Student result = studentRepository.findById("S001");
        assertNotNull(result);
        assertEquals("Zaky Arielsyah", result.getName());
    }

    @Test
    public void testFindById_NotFound() {
        Student result = studentRepository.findById("S999");
        assertNull(result);
    }

    @Test
    public void testUpdateStudent() {
        Student updated = new Student("S001", "Ariel", "ariel@pnc.ac.id",
                "Teknik Informatika", 4, 3.8, "ACTIVE");
        studentRepository.update(updated);
        Student result = studentRepository.findById("S001");
        assertEquals("Ariel", result.getName());
        assertEquals(3.8, result.getGpa());
    }

    @Test
    public void testGetCompletedCourses() {
        List<Course> courses = studentRepository.getCompletedCourses("S001");
        assertEquals(2, courses.size());
        assertEquals("Pemrograman Dasar", courses.get(0).getCourseName());
    }
}
