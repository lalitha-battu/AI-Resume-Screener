package com.example.resume.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class ResumeResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String candidateName;
    private String email;
    private int score;

    private String matchedSkills;
    private String missingSkills;

    // Default Constructor
    public ResumeResult() {
    }

    // Parameterized Constructor
    public ResumeResult(int id, String candidateName, String email, int score, String matchedSkills, String missingSkills) {
        this.id = id;
        this.candidateName = candidateName;
        this.email = email;
        this.score = score;
        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
    }

    // Getter for id
    public int getId() {
        return id;
    }

    // Setter for id
    public void setId(int id) {
        this.id = id;
    }

    // Getter for candidateName
    public String getCandidateName() {
        return candidateName;
    }

    // Setter for candidateName
    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }

    // Getter for email
    public String getEmail() {
        return email;
    }

    // Setter for email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter for score
    public int getScore() {
        return score;
    }

    // Setter for score
    public void setScore(int score) {
        this.score = score;
    }

    // Getter for matchedSkills
    public String getMatchedSkills() {
        return matchedSkills;
    }

    // Setter for matchedSkills
    public void setMatchedSkills(String matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    // Getter for missingSkills
    public String getMissingSkills() {
        return missingSkills;
    }

    // Setter for missingSkills
    public void setMissingSkills(String missingSkills) {
        this.missingSkills = missingSkills;
    }
}
