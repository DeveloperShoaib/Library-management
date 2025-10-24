package com.example.demo.repositories;

import com.example.demo.entities.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {
    List<Issue> findByReturnDateNotNull(); // Returned books ke liye
}
