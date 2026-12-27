package com.example.SpringAOP.service;

import com.example.SpringAOP.dto.Student;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import com.example.SpringAOP.repository.StudentRepository;

@Component
public class StudentServiceImpl implements StudentService{

    private StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @Override
    public void createStudent(Student student) {
        studentRepository.save(student);
    }
}
