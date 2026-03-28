package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private List<Enrollment> enrollments = new ArrayList<>();

    public void enroll(String studentId, String courseId) {
        enrollments.add(new Enrollment("E" + (enrollments.size()+1), studentId, courseId));
    }

    public void viewEnrollments() {
        for (Enrollment e : enrollments) {
            System.out.println(e.getStudentId() + " -> " + e.getCourseId());
        }
    }
}