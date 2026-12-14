
package com.example.StudentAttendenceSystem;

import java.util.ArrayList;

class Student {
    int id;
    String name;
    int totalClasses;
    int presentClasses;

    Student(int id, String name, int totalClasses, int presentClasses) {
        this.id = id;
        this.name = name;
        this.totalClasses = totalClasses;
        this.presentClasses = presentClasses;
    }

    double getPercentage() {
        return (presentClasses * 100.0) / totalClasses;
    }
}

public class App {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "Rahul", 20, 18));
        students.add(new Student(102, "Priya", 20, 16));
        students.add(new Student(103, "Arun", 20, 19));
        students.add(new Student(104, "Sneha", 20, 14));

        System.out.println("======================================");
        System.out.println("  STUDENT ATTENDANCE MANAGEMENT SYSTEM");
        System.out.println("======================================");

        System.out.println("\nStudent Attendance Report:\n");

        for (Student student : students) {
            System.out.println("Student ID: " + student.id);
            System.out.println("Student Name: " + student.name);
            System.out.println("Total Classes: " + student.totalClasses);
            System.out.println("Present Classes: " + student.presentClasses);
            System.out.printf("Attendance: %.2f%%%n", student.getPercentage());

            if (student.getPercentage() >= 75) {
                System.out.println("Status: Eligible");
            } else {
                System.out.println("Status: Not Eligible");
            }

            System.out.println("--------------------------------------");
        }

        System.out.println("\nAttendance report generated successfully!");
    }
}
