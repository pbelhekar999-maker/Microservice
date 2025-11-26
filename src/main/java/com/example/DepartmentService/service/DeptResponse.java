package com.example.DepartmentService.service;

import lombok.Getter;
import lombok.Setter;


public class DeptResponse {

    private String message;
    private String status;
    private int statusCode;
    private String userId;

    // Getters and Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getStatusCode() { return statusCode; }
    public void setStatusCode(int statusCode) { this.statusCode = statusCode; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

}
