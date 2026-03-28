package com.airtribe.learntrack;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentServiceImpl();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        while (true) {
            try {
                System.out.println("\n1. Add Student 2. View Students 3. Add Course 4. Enroll 5. View Enrollments 0. Exit");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> {
                        System.out.print("First Name: ");
                        String firstName = sc.nextLine();
                        System.out.print("Last Name: ");
                        String lastName = sc.nextLine();
                        studentService.addStudent(new Student(firstName, lastName));
                    }
                    case 2 -> studentService.listStudents().forEach(System.out::println);
                    case 3 -> {
                        System.out.print("Course Name: ");
                        String courseName = sc.nextLine();
                        courseService.addCourse(courseName, "desc", 4);
                    }
                    case 4 -> {
                        System.out.print("Student ID: ");
                        String studentId = sc.nextLine();
                        System.out.print("Course ID: ");
                        String courseId = sc.nextLine();
                        enrollmentService.enroll(studentId, courseId);
                    }
                    case 5 -> enrollmentService.viewEnrollments();
                    case 0 -> {
                        sc.close();
                        return;
                    }
                    default -> System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number");
            }
        }
    }
}