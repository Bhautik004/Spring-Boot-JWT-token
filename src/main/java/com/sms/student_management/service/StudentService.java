package com.sms.student_management.service;

import com.sms.student_management.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {

    Student saveStudent(Student student);

    Page<Student> getAllStudents(Pageable pageable);

    Student getStudentById(Long id);

    void deleteStudent(Long id);
}
