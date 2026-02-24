package com.klu.election.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.election.entity.Issue;
import com.klu.election.repository.IssueRepository;

@Service
public class IssueService {

    @Autowired
    private IssueRepository issueRepository;

    // save issue
    public Issue saveIssue(Issue issue) {
        issue.setStatus("PENDING");
        return issueRepository.save(issue);
    }

    // ✅ VERY IMPORTANT — this fixes your error
    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }
}