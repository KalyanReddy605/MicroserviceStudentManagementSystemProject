package com.longbow.subject_service.serviceclient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.longbow.subject_service.dto.ProfessorDTO;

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
	

}
