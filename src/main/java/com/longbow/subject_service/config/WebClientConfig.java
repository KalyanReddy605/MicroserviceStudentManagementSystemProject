package com.longbow.subject_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
	
	@Value("${student.service.url}")
    private String studentUrl;

    

    @Value("${professor.service.url}")
    private String professorUrl;

    @Value("${admissionrecord.service.url}")
    private String admissionRecordUrl;

    @Bean(name="studentWebClient")
    public WebClient studentWebClient() {
        return WebClient.builder()
                .baseUrl(studentUrl)
                .build();
    }


    @Bean(name="professorWebClient")
    public WebClient professorWebClient() {
        return WebClient.builder()
                .baseUrl(professorUrl)
                .build();
    }

    @Bean(name="admissionRecordWebClient")
    public WebClient admissionRecordWebClient() {
        return WebClient.builder()
                .baseUrl(admissionRecordUrl)
                .build();
    }
	
	
	
	


}
