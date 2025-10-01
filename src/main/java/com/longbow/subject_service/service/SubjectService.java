package com.longbow.subject_service.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.longbow.subject_service.dto.ProfessorDTO;
import com.longbow.subject_service.dto.StudentDTO;
import com.longbow.subject_service.dto.SubjectResponseWithProfessor;
import com.longbow.subject_service.dto.SubjectResponseWithStudents;
import com.longbow.subject_service.model.Subject;
import com.longbow.subject_service.repository.SubjectRepository;
import com.longbow.subject_service.serviceclient.ProfessorClient;
import com.longbow.subject_service.serviceclient.StudentClient;

@Service
public class SubjectService {
	private final SubjectRepository subjectRepository;

	public SubjectService(SubjectRepository subjectRepository) {
		this.subjectRepository = subjectRepository;
	}
	@Autowired
	
	StudentClient studentClient;
	
	@Autowired
	ProfessorClient professorClient;
	
	public Subject createSubject(Subject subject) {
		return subjectRepository.save(subject);
	}

	public List<Subject> getAllSubjects() {
		return subjectRepository.findAll();
	}

	public Subject getSubjectById(Long id) {
		return subjectRepository.findById(id).get();			
	}

	public void deleteSubject(Long id) {
		Subject subject = getSubjectById(id);
		subjectRepository.delete(subject);
	}
	public SubjectResponseWithStudents getSubjectWithStudents(long id) {
		Subject subject = subjectRepository.findById(id).get();
		List<StudentDTO> studentByIds = studentClient.getStudentByIds(subject.getStudentIds());
		
		SubjectResponseWithStudents s = new SubjectResponseWithStudents();
		s.setId(subject.getId());
		s.setTitle(subject.getTitle());
		s.setStudents(studentByIds);
		return s;
		
	}
	public SubjectResponseWithProfessor getSubjectwithProfessors(long id) {
		Subject subject = subjectRepository.findById(id).get();
		ProfessorDTO professorById = professorClient.getProfessorById(subject.getProfessorId());
		SubjectResponseWithProfessor p = new SubjectResponseWithProfessor();
		p.setId(subject.getId());
		p.setTitle(subject.getTitle());
		p.setProfessor(professorById);
		return p;
	}

}

