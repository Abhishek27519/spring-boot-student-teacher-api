package com.example.studentteacher.service;

import com.example.studentteacher.dto.StudentDTO;
import java.util.List;

public interface StudentService {
    StudentDTO createStudent(StudentDTO studentDto);
    StudentDTO getStudentById(Long id);
    List<StudentDTO> getAllStudents();
    StudentDTO updateStudent(Long id, StudentDTO studentDto);
    void deleteStudent(Long id);
    List<String> getTeachersByStudentId(Long studentId); // Requirement 3
}