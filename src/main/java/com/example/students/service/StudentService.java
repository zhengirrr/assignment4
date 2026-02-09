package com.example.students.service;

import com.example.students.model.dto.StudentDTO;
import com.example.students.model.entity.Student;

import java.util.List;

public interface StudentService {
    Student create(StudentDTO dto);

    Student getById(Long id);

    List<Student> getAll();

    Student update(Long id, StudentDTO dto);

    void delete(Long id);

}