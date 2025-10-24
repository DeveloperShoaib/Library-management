package com.example.demo.controllerclasess;

import com.example.demo.entities.Issue;
import com.example.demo.repositories.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/issues")
public class IssueController {

    @Autowired
    private IssueRepository issueRepository;

    // Show Issue Book page
    @GetMapping("/issue")
    public String showIssueForm(Model model) {
        model.addAttribute("issuedBooks", issueRepository.findAll()); // list of all issued
        return "issue-book";
    }

    // Handle issue form
    @PostMapping("/issue")
    public String issueBook(@RequestParam Long studentId,
                            @RequestParam Long bookId,
                            Model model) {
        Issue issue = new Issue();
        issue.setStudentId(studentId);
        issue.setBookId(bookId);
        issue.setIssueDate(LocalDate.now());
        issueRepository.save(issue);

        model.addAttribute("message", "Book issued successfully!");
        model.addAttribute("issuedBooks", issueRepository.findAll());
        return "issue-book";
    }

    // Show Return Book page
    @GetMapping("/return")
    public String showReturnForm(Model model) {
        List<Issue> returnedBooks = issueRepository.findAll()
                .stream()
                .filter(i -> i.getReturnDate() != null)
                .collect(Collectors.toList());

        model.addAttribute("returnedBooks", returnedBooks);
        return "return-book";
    }

    // Handle return form
    @PostMapping("/return")
    public String returnBook(@RequestParam Long issueId, Model model) {
        Issue issue = issueRepository.findById(issueId).orElse(null);
        if (issue != null && issue.getReturnDate() == null) {
            issue.setReturnDate(LocalDate.now());
            issueRepository.save(issue);
        }

        model.addAttribute("message", "Book returned successfully!");
        List<Issue> returnedBooks = issueRepository.findAll()
                .stream()
                .filter(i -> i.getReturnDate() != null)
                .collect(Collectors.toList());
        model.addAttribute("returnedBooks", returnedBooks);

        return "return-book";
    }
}
