package com.longbow.student_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.longbow.student_service.dto.ProfessorDTO;
import com.longbow.student_service.dto.StudentWithProfessorDTO;
import com.longbow.student_service.dto.StudentWithSubjectDTO;
import com.longbow.student_service.dto.SubjectDTO;
import com.longbow.student_service.model.Student;
import com.longbow.student_service.repository.StudentRepository;
import com.longbow.student_service.serviceclient.ProfessorClient;
import com.longbow.student_service.serviceclient.SubjectClient;

@Service
public class StudentService {

	private final StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}
	@Autowired
	ProfessorClient professorClient;
	@Autowired
	SubjectClient subjectClient;

	public Student createStudent(Student student) {
		return studentRepository.save(student);
	}

	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

	public Student getStudentById(Long id) {
		return studentRepository.findById(id).get();			
	}

	public void deleteStudent(Long id) {
		Student student = getStudentById(id);
		studentRepository.delete(student);
	}
	public StudentWithProfessorDTO getStudentWithProfessor(Long id) {
		Student student = studentRepository.findById(id).get();
		
		List<ProfessorDTO> ids = professorClient.getProfessorByIds(student.getProfessorId());
		
		StudentWithProfessorDTO a = new StudentWithProfessorDTO();
		a.setId(student.getId());
		a.setName(student.getName());
		a.setProfessors(ids);
		return a;
		
	}
	public StudentWithSubjectDTO getStudentWithSubject(Long id) {
		Student student = studentRepository.findById(id).get();
		List<SubjectDTO> subjectsByIds = subjectClient.getSubjectsByIds(student.getSubjectId());
		StudentWithSubjectDTO b = new StudentWithSubjectDTO();
		b.setId(student.getId());
		b.setName(student.getName());
		b.setSubjects(subjectsByIds);
		return b;
	}
}

