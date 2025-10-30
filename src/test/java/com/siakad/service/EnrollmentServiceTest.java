package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Enrollment;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EnrollmentServiceTest {

    private StudentRepository studentRepo;
    private CourseRepository courseRepo;
    private NotificationService notificationService;
    private GradeCalculator gradeCalculator;
    private EnrollmentService enrollmentService;

    private boolean emailSent;

    @BeforeEach
    public void setUp() {
        // Stub mahasiswa
        studentRepo = new StudentRepository() {
            @Override
            public Student findById(String studentId) {
                if ("S001".equals(studentId)) {
                    return new Student("S001", "Zaky", "zaky@pnc.ac.id",
                            "Teknik Informatika", 3, 3.5, "ACTIVE");
                }
                if ("S002".equals(studentId)) {
                    return new Student("S002", "Ariel", "ariel@pnc.ac.id",
                            "Teknik Informatika", 4, 3.0, "SUSPENDED");
                }
                if ("S003".equals(studentId)) {
                    return new Student("S003", "Dina", "dina@pnc.ac.id",
                            "Teknik Informatika", 3, 3.2, "ACTIVE");
                }
                return null;
            }

            @Override
            public void update(Student student) {
                // Tidak digunakan di sini
            }

            @Override
            public java.util.List<Course> getCompletedCourses(String studentId) {
                if ("S001".equals(studentId)) {
                    // S001 sudah pernah ambil satu course
                    return java.util.List.of(new Course("IF001", "Algoritma", 3, 30, 25, "Dr. Zaky"));
                }
                return java.util.Collections.emptyList(); // belum pernah ambil course
            }
        };

        // Stub mata kuliah
        courseRepo = new CourseRepository() {
            private Course course = new Course("IF101", "Pemrograman Dasar", 3, 40, 20, "Dr. Zaky");

            @Override
            public Course findByCourseCode(String courseCode) {
                if ("IF101".equals(courseCode)) return course;
                return null;
            }

            @Override
            public void update(Course updatedCourse) {
                this.course = updatedCourse;
            }

            @Override
            public boolean isPrerequisiteMet(String studentId, String courseCode) {
                // Hanya S003 yang gagal prasyarat
                return !"S003".equals(studentId);
            }
        };

        // Mock sederhana untuk notifikasi
        notificationService = new NotificationService() {
            @Override
            public void sendEmail(String email, String subject, String message) {
                emailSent = true;
            }

            @Override
            public void sendSMS(String phone, String message) {
                // Tidak digunakan
            }
        };

        gradeCalculator = new GradeCalculator();
        enrollmentService = new EnrollmentService(studentRepo, courseRepo, notificationService, gradeCalculator);
    }

    // ==============================================
    // Test untuk enrollCourse()
    // ==============================================

    @Test
    public void testEnrollCourse_Success() {
        emailSent = false;

        Enrollment enrollment = enrollmentService.enrollCourse("S001", "IF101");

        assertNotNull(enrollment);
        assertEquals("S001", enrollment.getStudentId());
        assertEquals("IF101", enrollment.getCourseCode());
        assertEquals("APPROVED", enrollment.getStatus());
        assertTrue(emailSent, "Email konfirmasi harus terkirim");
    }

    @Test
    public void testEnrollCourse_StudentNotFound() {
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.enrollCourse("S999", "IF101"));
    }

    @Test
    public void testEnrollCourse_StudentSuspended() {
        assertThrows(EnrollmentException.class, () ->
                enrollmentService.enrollCourse("S002", "IF101"));
    }

    @Test
    public void testEnrollCourse_CourseNotFound() {
        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.enrollCourse("S001", "IF404"));
    }

    @Test
    public void testEnrollCourse_CourseFull() {
        Course fullCourse = new Course("IF101", "Pemrograman Dasar", 3, 40, 40, "Dr. Zaky");
        courseRepo.update(fullCourse);

        assertThrows(CourseFullException.class, () ->
                enrollmentService.enrollCourse("S001", "IF101"));
    }

    @Test
    public void testEnrollCourse_PrerequisiteNotMet() {
        assertThrows(PrerequisiteNotMetException.class, () ->
                enrollmentService.enrollCourse("S003", "IF101"));
    }

    // ==============================================
    // Test untuk validateCreditLimit()
    // ==============================================

    @Test
    public void testValidateCreditLimit_WithinLimit() {
        boolean result = enrollmentService.validateCreditLimit("S001", 21);
        assertTrue(result);
    }

    @Test
    public void testValidateCreditLimit_ExceedLimit() {
        boolean result = enrollmentService.validateCreditLimit("S001", 30);
        assertFalse(result);
    }

    @Test
    public void testValidateCreditLimit_StudentNotFound() {
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.validateCreditLimit("S404", 20));
    }

    // ==============================================
    // Test untuk dropCourse()
    // ==============================================

    @Test
    public void testDropCourse_Success() {
        emailSent = false;
        enrollmentService.dropCourse("S001", "IF101");
        assertTrue(emailSent, "Email konfirmasi drop harus terkirim");
    }

    @Test
    public void testDropCourse_StudentNotFound() {
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.dropCourse("S404", "IF101"));
    }

    @Test
    public void testDropCourse_CourseNotFound() {
        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.dropCourse("S001", "IF999"));
    }
}
