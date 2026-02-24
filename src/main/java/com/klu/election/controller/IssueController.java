package com.klu.election.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.election.entity.Issue;
import com.klu.election.service.IssueService;

@RestController
@RequestMapping("/issues")
@CrossOrigin
public class IssueController {

    @Autowired
    private IssueService issueService;

    @PostMapping("/report")
    public Issue reportIssue(@RequestBody Issue issue) {
        return issueService.saveIssue(issue);
    }

    @GetMapping("/all")
    public List<Issue> getAllIssues() {
        return issueService.getAllIssues();
    }
}