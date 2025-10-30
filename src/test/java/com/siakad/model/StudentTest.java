package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testDefaultConstructorAndSetters() {
        Student s = new Student();
        s.setStudentId("S001");
        s.setName("Zaky Arielsyah");
        s.setEmail("zaky@pnc.ac.id");
        s.setMajor("RKS");
        s.setSemester(3);
        s.setGpa(3.75);
        s.setAcademicStatus("ACTIVE");

        assertEquals("S001", s.getStudentId());
        assertEquals("Zaky Arielsyah", s.getName());
        assertEquals("zaky@pnc.ac.id", s.getEmail());
        assertEquals("RKS", s.getMajor());
        assertEquals(3, s.getSemester());
        assertEquals(3.75, s.getGpa());
        assertEquals("ACTIVE", s.getAcademicStatus());
    }

    @Test
    void testFullConstructor() {
        Student s = new Student("S002", "Fajar", "fajar@pnc.ac.id", "TKJ", 5, 2.95, "PROBATION");

        assertEquals("S002", s.getStudentId());
        assertEquals("Fajar", s.getName());
        assertEquals("fajar@pnc.ac.id", s.getEmail());
        assertEquals("TKJ", s.getMajor());
        assertEquals(5, s.getSemester());
        assertEquals(2.95, s.getGpa());
        assertEquals("PROBATION", s.getAcademicStatus());
    }
}
