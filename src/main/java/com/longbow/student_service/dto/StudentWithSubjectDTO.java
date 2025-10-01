package com.longbow.student_service.dto;

import java.util.List;

public class StudentWithSubjectDTO {
	
	private long id;
	private String name;
	private List<SubjectDTO> subjects;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<SubjectDTO> getSubjects() {
		return subjects;
	}
	public void setSubjects(List<SubjectDTO> subjects) {
		this.subjects = subjects;
	}
	public StudentWithSubjectDTO(long id, String name, List<SubjectDTO> subjects) {
		super();
		this.id = id;
		this.name = name;
		this.subjects = subjects;
	}
	public StudentWithSubjectDTO() {
		super();
	}
	
	
	

}
