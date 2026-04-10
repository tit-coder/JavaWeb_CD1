package com.fsoft.polls.model;

import java.util.List;

public class Question {
    private int questionId;
    private String content;
    private boolean isMultiple;
    private boolean isRequired;
    private List<Answer> answers;

    // Constructors, getters, setters
    public Question() {}

    public int getQuestionId() { return questionId; }
    public void setQuestionId(int questionId) { this.questionId = questionId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public boolean isMultiple() { return isMultiple; }
    public void setMultiple(boolean multiple) { isMultiple = multiple; }
    public boolean isRequired() { return isRequired; }
    public void setRequired(boolean required) { isRequired = required; }
    public List<Answer> getAnswers() { return answers; }
    public void setAnswers(List<Answer> answers) { this.answers = answers; }
}