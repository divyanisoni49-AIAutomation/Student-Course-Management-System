package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class StudentServiceImpl extends StudentService {
    private final Map<String, Student> store = new ConcurrentHashMap<>();

    @Override
    public boolean addStudent(Student student) {
        if (student == null || student.getId() == null) {
            return false;
        }
        return store.putIfAbsent(student.getId(), student) == null;
    }

    @Override
    public boolean removeStudent(String id) {
        if (id == null) {
            return false;
        }
        return store.remove(id) != null;
    }

    @Override
    public boolean updateStudent(Student student) {
        if (student == null || student.getId() == null) {
            return false;
        }
        if (!store.containsKey(student.getId())) {
            return false;
        }
        store.put(student.getId(), student);
        return true;
    }

    @Override
    public ArrayList<Student> listStudents() {
        return new ArrayList<>(store.values());
    }
}

