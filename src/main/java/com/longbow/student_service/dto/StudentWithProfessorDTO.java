package com.longbow.student_service.dto;

import java.util.List;

public class StudentWithProfessorDTO {
	
	private long id;
	private String name;
	
	private List<ProfessorDTO>professors;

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

	public List<ProfessorDTO> getProfessors() {
		return professors;
	}

	public void setProfessors(List<ProfessorDTO> professors) {
		this.professors = professors;
	}

	public StudentWithProfessorDTO(long id, String name, List<ProfessorDTO> professors) {
		super();
		this.id = id;
		this.name = name;
		this.professors = professors;
	}

	public StudentWithProfessorDTO() {
		super();
	}
	
	
	

}
