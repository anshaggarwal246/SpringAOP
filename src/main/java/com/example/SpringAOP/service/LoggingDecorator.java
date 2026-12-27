package com.example.SpringAOP.service;

import com.example.SpringAOP.dto.Student;
import org.apache.juli.logging.Log;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
public class LoggingDecorator implements StudentService{

    private StudentServiceImpl studentServiceimpl;

    public LoggingDecorator(StudentServiceImpl studentServiceimpl){
        this.studentServiceimpl = studentServiceimpl;
    }

    @Override
    public void createStudent(Student student) {
        LoggingServiceUtil.logStart("StudentServiceImpl", "createStudent");

        studentServiceimpl.createStudent(student);

        LoggingServiceUtil.logEnd("StudentServiceImpl", "createStudent");
    }
}
