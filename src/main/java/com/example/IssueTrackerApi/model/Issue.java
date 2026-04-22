package com.example.IssueTrackerApi.model;

public class Issue {

    private  int id;
    private  String title;
    private String descrption ;
    private  String status;
    private  String priority;


    public Issue(){

    }

    public Issue(int id, String title, String descrption, String status, String priority) {
        this.id = id;
        this.title = title;
        this.descrption = descrption;
        this.status = status;
        this.priority = priority;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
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
}
