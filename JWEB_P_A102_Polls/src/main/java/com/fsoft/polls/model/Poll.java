package com.fsoft.polls.model;

import java.util.Date;
import java.util.List;

public class Poll {
    private int pollId;
    private String title;
    private String description;
    private int status; // 1: active, 0: inactive
    private Date createdDate;
    private List<Question> questions;

    // Constructors, getters, setters
    public Poll() {}

    public Poll(int pollId, String title, String description, int status) {
        this.pollId = pollId;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    // Getters & Setters (tự generate trong Eclipse)
    public int getPollId() { return pollId; }
    public void setPollId(int pollId) { this.pollId = pollId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }
    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
}