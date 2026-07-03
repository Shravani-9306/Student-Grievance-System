package com.example.studentgrievancesystem;

public class Grievance {
    private String grievanceId;
    private String description;
    private String studentId;
    private String priority;
    private String status;
    private String adminSolution;

    public Grievance() {
    }


    public Grievance(String grievanceId, String description, String studentId, String priority, String status, String adminSolution) {
        this.grievanceId = grievanceId;
        this.description = description;
        this.studentId = studentId;
        this.priority = priority;
        this.status = status;
        this.adminSolution = adminSolution;
    }


    public String getGrievanceId() {
        return grievanceId;
    }

    public void setGrievanceId(String grievanceId) {
        this.grievanceId = grievanceId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAdminSolution() {
        return adminSolution;
    }

    public void setAdminSolution(String adminSolution) {
        this.adminSolution = adminSolution;
    }
}
