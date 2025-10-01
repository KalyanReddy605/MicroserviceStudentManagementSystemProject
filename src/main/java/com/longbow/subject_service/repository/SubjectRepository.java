package com.longbow.subject_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.longbow.subject_service.model.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

}
