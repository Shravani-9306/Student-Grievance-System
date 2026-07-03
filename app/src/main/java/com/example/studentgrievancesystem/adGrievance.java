package com.example.studentgrievancesystem;

public class adGrievance {
    private String category;
    private String contactInfo;
    private String description;
    private String priority;
    private String attachment;
    private String solution;
    public adGrievance() {
    }


    public adGrievance(String category, String contactInfo, String description, String priority, String attachment, String solution) {
        this.category = category;
        this.contactInfo = contactInfo;
        this.description = description;
        this.priority = priority;
        this.attachment = attachment;
        this.solution = solution;
    }


    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public String getSolution() {
        return solution;
    }

    public void setSolution(String solution) {
        this.solution = solution;
    }
}
