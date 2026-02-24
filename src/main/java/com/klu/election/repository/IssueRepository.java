package com.klu.election.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.election.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Long> {

}