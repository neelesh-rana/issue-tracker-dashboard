package com.example.IssueTrackerApi.controller;


import com.example.IssueTrackerApi.dto.request.CreateIssueRequest;
import com.example.IssueTrackerApi.dto.request.UpdateStatusRequest;
import com.example.IssueTrackerApi.dto.response.IssueResponse;
import com.example.IssueTrackerApi.service.IssueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/issues")
public class IssueController {




    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    public IssueResponse createIssue(@RequestBody CreateIssueRequest request) {
        return issueService.createIssue(request);
    }

    @GetMapping
    public List<IssueResponse> getAllIssues() {
        return issueService.getAllIssues();
    }





    @GetMapping("/{id}")
    public IssueResponse getIssueById(@PathVariable int id) {
        return issueService.getIssueById(id);
    }

    @PutMapping("/{id}")
    public IssueResponse updateStatus(
            @PathVariable int id,
            @RequestBody UpdateStatusRequest request) {

        return issueService.updateStatus(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteIssue(@PathVariable int id) {
        issueService.deleteIssue(id);
    }
}
