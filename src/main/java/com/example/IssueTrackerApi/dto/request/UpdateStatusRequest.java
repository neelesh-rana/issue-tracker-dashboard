package com.example.IssueTrackerApi.dto.request;

public class UpdateStatusRequest {
    private  String status ;

    public UpdateStatusRequest() {
    }
    public String getStatus() {
        return status;
    }

    public UpdateStatusRequest(String status) {
        this.status = status;
    }
}
