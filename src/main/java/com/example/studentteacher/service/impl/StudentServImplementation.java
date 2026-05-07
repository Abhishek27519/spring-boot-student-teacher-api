package com.example.studentteacher.service.impl;

import com.example.studentteacher.dto.StudentDTO;
import com.example.studentteacher.entity.Student;
import com.example.studentteacher.entity.StudentTeacher;
import com.example.studentteacher.repository.StudentRepository;
import com.example.studentteacher.repository.StudentTeacherRepository;
import com.example.studentteacher.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServImplementation implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentTeacherRepository studentTeacherRepository;

    @Override
    public StudentDTO createStudent(StudentDTO studentDto) {
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());

        Student savedStudent = studentRepository.save(student);
        return mapToDTO(savedStudent);
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Optional<Student> studentOpt = studentRepository.findById(id);
        if (studentOpt.isPresent()) {
            return mapToDTO(studentOpt.get());
        }
        throw new RuntimeException("Student not found with id: " + id);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDTO> dtos = new ArrayList<>();

        for (Student s : students) {
            dtos.add(mapToDTO(s));
        }
        return dtos;
    }

    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDto) {
        Optional<Student> studentOpt = studentRepository.findById(id);

        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            student.setName(studentDto.getName());
            student.setEmail(studentDto.getEmail());
            Student updated = studentRepository.save(student);
            return mapToDTO(updated);
        }
        throw new RuntimeException("Cannot update. Student not found with id: " + id);
    }

    @Override
    public void deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
        } else {
            throw new RuntimeException("Cannot delete. Student not found with id: " + id);
        }
    }

    @Override
    public List<String> getTeachersByStudentId(Long studentId) {
        // Get all related teachers by student id
        List<StudentTeacher> connections = studentTeacherRepository.findByStudentId(studentId);
        List<String> teacherNames = new ArrayList<>();

        for (StudentTeacher st : connections) {
            // Get the name from the Teacher object inside the junction record
            teacherNames.add(st.getTeacher().getName());
        }

        return teacherNames;
    }

    // Manual mapping helper
    private StudentDTO mapToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        return dto;
    }
}