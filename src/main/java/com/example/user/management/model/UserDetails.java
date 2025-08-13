package com.example.user.management.model;

public class UserDetails {

    private String userName;
    private Long userId;

    public UserDetails(String userName, Long userId) {
        this.userName = userName;
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
