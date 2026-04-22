package com.example.IssueTrackerApi.dto.request;

public class CreateIssueRequest {
    private  String title;
    private String descrption;
    private String priority;


    public CreateIssueRequest() {
    }

    public CreateIssueRequest(String title, String descrption, String priority) {
        this.title = title;
        this.descrption = descrption;
        this.priority = priority;
    }


    public String getTitle() {
        return title;
    }

    public String getDescrption() {
        return descrption;
    }

    public String getPriority() {
        return priority;
    }
}
