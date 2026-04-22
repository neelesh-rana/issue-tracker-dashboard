package com.example.IssueTrackerApi.service;

import com.example.IssueTrackerApi.dto.request.CreateIssueRequest;
import com.example.IssueTrackerApi.dto.request.UpdateStatusRequest;
import com.example.IssueTrackerApi.dto.response.IssueResponse;
import com.example.IssueTrackerApi.model.Issue;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class IssueService {


   private List<Issue> issues= new ArrayList<>();

    private int nextId=1 ;



    public  IssueResponse createIssue(CreateIssueRequest request){
        Issue issue = new Issue(
                nextId,
                request.getTitle(),
                request.getDescrption(),
                "OPEN",
                request.getPriority()
        );
        issues.add(issue);
        nextId++;


        return new IssueResponse(
                issue.getId(),
                issue.getTitle(),
                issue.getStatus(),
                issue.getDescrption(),
                issue.getPriority()
        );

    }

    public List<IssueResponse> getAllIssues() {

        List<IssueResponse> responseList = new ArrayList<>();

        for (Issue issue : issues) {

            responseList.add(
                    new IssueResponse(
                            issue.getId(),
                            issue.getTitle(),
                            issue.getStatus(),
                            issue.getDescrption(),
                            issue.getPriority()
                    )
            );
        }

        return responseList;
    }




    public IssueResponse getIssueById(int id) {

        for (Issue issue : issues) {

            if (issue.getId() == id) {

                return new IssueResponse(
                        issue.getId(),
                        issue.getTitle(),
                        issue.getStatus(),
                        issue.getDescrption(),
                        issue.getPriority()
                );
            }
        }

        return null;
    }


    public IssueResponse updateStatus(int id, UpdateStatusRequest request) {

        for (Issue issue : issues) {

            if (issue.getId() == id) {

                issue.setStatus(request.getStatus());

                return new IssueResponse(
                        issue.getId(),
                        issue.getTitle(),
                        issue.getStatus(),
                        issue.getDescrption(),
                        issue.getPriority()
                );
            }
        }

        return null;
    }


    public void deleteIssue(int id) {

        issues.removeIf(issue -> issue.getId() == id);

    }


}
