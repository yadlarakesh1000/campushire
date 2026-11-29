package com.campushire.service;


import java.util.ArrayList;
import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.campushire.dto.StudentRequest;
import com.campushire.dto.StudentResponse;
import com.campushire.entity.Student;
import com.campushire.event.StudentRegisteredEvent;
import com.campushire.exception.ResourceNotFoundException;
import com.campushire.mapper.JobMapper;
import com.campushire.mapper.StudentMapper;
import com.campushire.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor
public class StudentService {
     private  final StudentMapper studentMapper;
    private final StudentRepository studentRepository;
    private final ApplicationEventPublisher publisher;

    public List<StudentResponse> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentResponse> responses = new ArrayList<>();
         for(Student student: students){
              responses.add(studentMapper.toResponse(student));
         }
         return responses;
    }

    public StudentResponse getStudentById(Long id) {
          return studentMapper.toResponse(findStudent(id));
    }
  
    public StudentResponse createStudent(StudentRequest request) {
        Student  student = studentMapper.toEntity(request);
        Student saved = studentRepository.save(student);
         publisher.publishEvent(new StudentRegisteredEvent(student.getId(), student.getEmail()));
        return studentMapper.toResponse(saved);
        //notifier.send(student.getEmail(),"welcome to campushire");
        //return studentRepository.save(student);
    }
      
    public StudentResponse updateStudent(Long id, StudentRequest request) {
         
        Student student = findStudent(id);
        student.setId(id);
        Student saved = studentRepository.save(student);
        return studentMapper.toResponse(saved);
    }

    public void deleteStudent(Long id) {
         findStudent(id);
        studentRepository.deleteById(id);
    }
    private Student findStudent(Long id){
         return studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }
}
