package com.example.SpringAOP.repository;

import com.example.SpringAOP.dto.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    public void save(Student student) {
        System.out.println("Student saved");

    }
}
