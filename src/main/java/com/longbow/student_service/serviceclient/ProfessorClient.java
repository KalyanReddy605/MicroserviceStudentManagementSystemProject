package com.longbow.student_service.serviceclient;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.longbow.student_service.dto.ProfessorDTO;

@Service
public class ProfessorClient {
	@Autowired
	@Qualifier("professorWebClient")
	private WebClient professorWebClients;
	
	public ProfessorDTO getProfessorById(long id) {
		return professorWebClients.get()
				.uri("/{id}",id)
				.retrieve()
                .bodyToMono(ProfessorDTO.class)
                .block();
	}
	public List<ProfessorDTO> getProfessorByIds(List<Long> ids){
		return ids.stream()
                .map(this::getProfessorById)
                .toList();
	}
	

}
