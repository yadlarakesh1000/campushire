package com.campushire.mapper;

import com.campushire.dto.StudentRequest;
import com.campushire.dto.StudentResponse;
import com.campushire.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequest request) {
        Student student = new Student();
        copy(request, student);
        return student;
    }

    public void copy(StudentRequest request, Student student) {
        student.setName(request.name());
        student.setEmail(request.email());
        student.setBranch(request.branch());
        student.setCgpa(request.cgpa());
    }

    public StudentResponse toResponse(Student student) {
        return new StudentResponse(student.getId(), student.getName(), student.getEmail(),
                student.getBranch(), student.getCgpa());
    }
}
