package com.longbow.student_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration
public class WebClientConfig {
	
    @Value("${subject.service.url}")
    private String subjectUrl;

    @Value("${professor.service.url}")
    private String professorUrl;

    @Value("${admissionrecord.service.url}")
    private String admissionRecordUrl;

    

    @Bean
    public WebClient subjectWebClient() {
        return WebClient.builder()
                .baseUrl(subjectUrl)
                .build();
    }

    @Bean
    public WebClient professorWebClient() {
        return WebClient.builder()
                .baseUrl(professorUrl)
                .build();
    }

    @Bean
    public WebClient admissionRecordWebClient() {
        return WebClient.builder()
                .baseUrl(admissionRecordUrl)
                .build();
    }
	
	
	
	


}
