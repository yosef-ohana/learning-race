package com.example.learningrace.responses;

public class AuthResponse extends BasicResponse {

    private String token;
    private String teacherName;

    public AuthResponse() {
    }

    public AuthResponse(boolean success, String message, String token, String teacherName) {
        super(success, message);
        this.token = token;
        this.teacherName = teacherName;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }
}