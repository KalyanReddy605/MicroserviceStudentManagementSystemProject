package com.longbow.student_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.longbow.student_service.dto.StudentWithProfessorDTO;
import com.longbow.student_service.dto.StudentWithSubjectDTO;
import com.longbow.student_service.model.Student;
import com.longbow.student_service.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Create Student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    // Get All Students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get Student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
 // ✅ Get student details along with professor(s)
    @GetMapping("/{id}/professors")
    public StudentWithProfessorDTO getStudentWithProfessors(@PathVariable Long id) { 
    	return studentService.getStudentWithProfessor(id);
    	}
 // ✅ Get student details along with subject(s)
    @GetMapping("/{id}/subjects")
    public StudentWithSubjectDTO getStudentWithSubjects(@PathVariable Long id) { 
    	return studentService.getStudentWithSubject(id); 
    	}
}