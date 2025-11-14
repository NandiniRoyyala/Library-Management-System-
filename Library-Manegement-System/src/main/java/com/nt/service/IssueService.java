package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.entity.Issue;

public interface IssueService {

	Issue saveIssue(Issue issue);

	List<Issue> getAllIssues();

	Optional<Issue> getIssueById(Long id);

	Issue updateIssue(Long id, Issue updatedIssue);

	boolean deleteIssue(Long id);

}
