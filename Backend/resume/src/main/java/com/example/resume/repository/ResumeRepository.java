package com.example.resume.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.resume.model.ResumeResult;

@Repository
public interface ResumeRepository extends JpaRepository<ResumeResult, Integer> {

}
