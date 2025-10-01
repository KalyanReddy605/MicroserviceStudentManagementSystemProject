package com.longbow.subject_service.dto;

import java.util.List;

public class SubjectResponseWithStudents {
	private long id ;
	private String title;
	private List<StudentDTO> students;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public List<StudentDTO> getStudents() {
		return students;
	}
	public void setStudents(List<StudentDTO> students) {
		this.students = students;
	}
	public SubjectResponseWithStudents(long id, String title, List<StudentDTO> students) {
		super();
		this.id = id;
		this.title = title;
		this.students = students;
	}
	public SubjectResponseWithStudents() {
		super();
	}
	
	

}
