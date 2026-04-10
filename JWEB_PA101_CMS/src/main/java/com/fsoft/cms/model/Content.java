package com.fsoft.cms.model;

public class Content {
    private int id;
    private String title;
    private String brief;
    private String content;
    private String createdDate;   // Quan trọng: tên phải là createdDate hoặc createDate
    private int authorId;

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBrief() { return brief; }
    public void setBrief(String brief) { this.brief = brief; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }

    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }
}