package com.longbow.student_service.model;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    private long id;
    private String name;
    @ElementCollection
    private List<Long> professorIds;
    @ElementCollection
    private List<Long> subjectIds;
    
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
	public List<Long> getProfessorId() {
		return professorIds;
	}
	public void setProfessorId(List<Long> professorIds) {
		this.professorIds = professorIds;
	}
	public List<Long> getSubjectId() {
		return subjectIds;
	}
	public void setSubjectId(List<Long> subjectIds) {
		this.subjectIds = subjectIds;
	}
	public Student(long id, String name, List<Long> professorIds, List<Long> subjectIds) {
		super();
		this.id = id;
		this.name = name;
		this.professorIds = professorIds;
		this.subjectIds = subjectIds;
	}
	public Student() {
		super();
	}
    

	
}
    
