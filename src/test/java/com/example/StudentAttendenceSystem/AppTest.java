
package com.example.StudentAttendenceSystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testAttendancePercentage() {
        Student student = new Student(101, "Rahul", 20, 18);

        assertEquals(90.0, student.getPercentage(), 0.01);
    }

    @Test
    public void testEligibleStudent() {
        Student student = new Student(102, "Priya", 20, 16);

        assertTrue(student.getPercentage() >= 75);
    }

    @Test
    public void testNotEligibleStudent() {
        Student student = new Student(104, "Sneha", 20, 14);

        assertFalse(student.getPercentage() >= 75);
    }

    @Test
    public void testPerfectAttendance() {
        Student student = new Student(103, "Arun", 20, 20);

        assertEquals(100.0, student.getPercentage(), 0.01);
    }
}
