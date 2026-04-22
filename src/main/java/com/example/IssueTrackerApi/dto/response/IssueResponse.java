package com.example.IssueTrackerApi.dto.response;


import com.example.IssueTrackerApi.dto.request.CreateIssueRequest;

public class IssueResponse {
    private  int id;
    private  String title;
    private String descrption ;
    private  String status;
    private  String priority;


    public IssueResponse(int id, String title, String status, String descrption, String priority) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.descrption = descrption;
        this.priority = priority;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescrption() {
        return descrption;
    }

    public void setDescrption(String descrption) {
        this.descrption = descrption;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public IssueResponse createIssue(CreateIssueRequest request) {
        return null;
    }
}
