package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public abstract class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(String firstName, String lastName, String email) {
        students.add(new Student(IdGenerator.getStudentId(), firstName, lastName, email));
    }

    public void addStudent(String firstName, String lastName) {
        students.add(new Student(IdGenerator.getStudentId(), firstName, lastName));
    }

    public abstract boolean addStudent(Student student);

    public abstract boolean removeStudent(String id);

    public abstract boolean updateStudent(Student student);

    public ArrayList<Student> listStudents() {
        for (Student s : students) {
            System.out.println(s.getDisplayName());
        }
        return null;
    }

    public Student getStudentById(String id) throws EntityNotFoundException {
        for (Student s : students) {
            if (s.getId().equals(id)) return s;
        }
        throw new EntityNotFoundException("Student not found");
    }

    public void deactivateStudent(String id) throws EntityNotFoundException {
        getStudentById(id).setActive(false);
    }
}