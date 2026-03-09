package com.sms.student_management.controller;


import com.sms.student_management.dto.StudentDTO;
import com.sms.student_management.entity.Student;
import com.sms.student_management.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public Student createStudent(@Valid @RequestBody StudentDTO studentDTO) {

        Student s = new Student();
        s.setName(studentDTO.getName());
        s.setEmail(studentDTO.getEmail());
        s.setCourse(studentDTO.getCourse());
        return studentService.saveStudent(s);
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public Page<Student> getAllStudents(Pageable pageable){
        System.out.println("Hi");
        return studentService.getAllStudents(pageable);
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

}
