package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Long> {

}
