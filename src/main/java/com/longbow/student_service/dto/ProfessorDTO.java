package com.longbow.student_service.dto;

public class ProfessorDTO {
	
	private long id;
	private String title;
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
	public ProfessorDTO(long id, String title) {
		super();
		this.id = id;
		this.title = title;
	}
	public ProfessorDTO() {
		super();
	}
	
	
	
	

}
