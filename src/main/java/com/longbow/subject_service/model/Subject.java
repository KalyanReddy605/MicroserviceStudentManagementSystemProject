package com.longbow.subject_service.model;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Subject {
	@Id
	private long id;
	private String title;
	private long professorId;
	@ElementCollection
	private List<Long> studentIds;
	
	public Subject(long id, String title, long professorId, List<Long> studentIds) {
		super();
		this.id = id;
		this.title = title;
		this.professorId = professorId;
		this.studentIds = studentIds;
	}
	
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
	public long getProfessorId() {
		return professorId;
	}
	public void setProfessorId(long professorId) {
		this.professorId = professorId;
	}
	public List<Long> getStudentIds() {
		return studentIds;
	}
	public void setStudentIds(List<Long> studentIds) {
		this.studentIds = studentIds;
	}
	public Subject() {
		super();
	}
	
	
	
	
	
}

