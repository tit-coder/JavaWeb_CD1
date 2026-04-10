package com.fsoft.polls.model;

import java.util.Date;

public class UserVoter {
    private int userId;
    private String ipAddress;
    private Date createdTime;

    public UserVoter() {}
    public UserVoter(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public Date getCreatedTime() { return createdTime; }
    public void setCreatedTime(Date createdTime) { this.createdTime = createdTime; }
}