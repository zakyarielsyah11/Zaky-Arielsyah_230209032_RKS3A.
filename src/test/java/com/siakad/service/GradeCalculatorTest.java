package com.siakad.service;

import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class GradeCalculator
 * Menguji seluruh fungsi: calculateGPA, determineAcademicStatus, dan calculateMaxCredits
 */
public class GradeCalculatorTest {

    private GradeCalculator gradeCalculator;

    @BeforeEach
    public void setUp() {
        gradeCalculator = new GradeCalculator();
    }

    // ===================================================
    // TEST: calculateGPA()
    // ===================================================

    @Test
    public void testCalculateGPA_NormalCase() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("IF101", 3, 3.7),
                new CourseGrade("IF102", 4, 3.0),
                new CourseGrade("IF103", 2, 3.3)
        );

        double gpa = gradeCalculator.calculateGPA(grades);
        // Expected = (3*3.7 + 4*3.0 + 2*3.3) / 9 = 29.7 / 9 = 3.3
        assertEquals(3.3, gpa, 0.01);
    }

    @Test
    public void testCalculateGPA_EmptyList() {
        double gpa = gradeCalculator.calculateGPA(Collections.emptyList());
        assertEquals(0.0, gpa);
    }

    @Test
    public void testCalculateGPA_NullList() {
        double gpa = gradeCalculator.calculateGPA(null);
        assertEquals(0.0, gpa);
    }

    @Test
    public void testCalculateGPA_InvalidGradePoint_ThrowsException() {
        List<CourseGrade> grades = Collections.singletonList(
                new CourseGrade("IF404", 3, 4.5)
        );
        assertThrows(IllegalArgumentException.class, () ->
                gradeCalculator.calculateGPA(grades));
    }

    @Test
    public void testCalculateGPA_ZeroCredits() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("IF999", 0, 4.0),
                new CourseGrade("IF888", 0, 3.0)
        );
        assertEquals(0.0, gradeCalculator.calculateGPA(grades));
    }

    // ===================================================
    // TEST: determineAcademicStatus()
    // ===================================================

    @Test
    public void testDetermineStatus_Semester1_Active() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.5, 1));
    }

    @Test
    public void testDetermineStatus_Semester1_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(1.9, 2));
    }

    @Test
    public void testDetermineStatus_Semester3_Active() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.3, 3));
    }

    @Test
    public void testDetermineStatus_Semester3_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.1, 4));
    }

    @Test
    public void testDetermineStatus_Semester3_Suspended() {
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.8, 4));
    }

    @Test
    public void testDetermineStatus_Semester5_Active() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(3.1, 6));
    }

    @Test
    public void testDetermineStatus_Semester5_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.1, 5));
    }

    @Test
    public void testDetermineStatus_Semester5_Suspended() {
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.5, 8));
    }

    @Test
    public void testDetermineStatus_InvalidGPA_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                gradeCalculator.determineAcademicStatus(-1, 3));
    }

    @Test
    public void testDetermineStatus_InvalidSemester_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                gradeCalculator.determineAcademicStatus(3.0, 0));
    }

    // ===================================================
    // TEST: calculateMaxCredits()
    // ===================================================

    @Test
    public void testCalculateMaxCredits_GPA3_0() {
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.5));
    }

    @Test
    public void testCalculateMaxCredits_GPA2_75() {
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.75));
    }

    @Test
    public void testCalculateMaxCredits_GPA2_2() {
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.2));
    }

    @Test
    public void testCalculateMaxCredits_GPA1_9() {
        assertEquals(15, gradeCalculator.calculateMaxCredits(1.9));
    }

    @Test
    public void testCalculateMaxCredits_InvalidGPA_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                gradeCalculator.calculateMaxCredits(4.5));
    }
}
