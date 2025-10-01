package com.longbow.subject_service.dto;

public class SubjectResponseWithProfessor {
	private long id;
	private String title;
	private ProfessorDTO professor;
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
	public ProfessorDTO getProfessor() {
		return professor;
	}
	public void setProfessor(ProfessorDTO professor) {
		this.professor = professor;
	}
	public SubjectResponseWithProfessor(long id, String title, ProfessorDTO professor) {
		super();
		this.id = id;
		this.title = title;
		this.professor = professor;
	}
	public SubjectResponseWithProfessor() {
		super();
	}
	
	

}
