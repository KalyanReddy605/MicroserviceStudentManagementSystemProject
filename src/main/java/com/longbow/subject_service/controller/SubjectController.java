package com.longbow.subject_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.longbow.subject_service.dto.SubjectResponseWithProfessor;
import com.longbow.subject_service.dto.SubjectResponseWithStudents;
import com.longbow.subject_service.model.Subject;
import com.longbow.subject_service.service.SubjectService;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    // Create Subject
    @PostMapping
    public Subject createSubject(@RequestBody Subject subject) {
        return subjectService.createSubject(subject);
    }

    // Get All Subjects
    @GetMapping
    public List<Subject> getAllSubjects() {
        return subjectService.getAllSubjects();
    }

    // Get Subject by ID
    @GetMapping("/{id}")
    public Subject getSubjectById(@PathVariable Long id) {
        return subjectService.getSubjectById(id);
    }

    // Delete Subject
    @DeleteMapping("/{id}")
    public void deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
    }
    
 // ✅ Get subject details with list of students
	@GetMapping("/{id}/students")
	public SubjectResponseWithStudents getSubjectWithStudents(@PathVariable long id) {
		return subjectService.getSubjectWithStudents(id);
	}
	
	// ✅ Get subject details with professor
	@GetMapping("/{id}/professor")
	public SubjectResponseWithProfessor getSubjectWithProfessor(@PathVariable long id) {
		return subjectService.getSubjectwithProfessors(id);
	}
}
