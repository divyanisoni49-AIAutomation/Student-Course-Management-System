package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

    public class CourseService {
        private List<Course> courses = new ArrayList<>();

        public void addCourse(String name, String desc, int weeks) {
            courses.add(new Course(IdGenerator.getNextCourseId(), name, desc, weeks));
        }

        public void listCourses() {
            for (Course c : courses) {
                System.out.println(c.getCourseName());

            }   }
            }

