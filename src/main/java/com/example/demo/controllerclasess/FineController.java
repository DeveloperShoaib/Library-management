package com.example.demo.controllerclasess;

import com.example.demo.entities.Issue;
import com.example.demo.entities.Student;
import com.example.demo.entities.Book;
import com.example.demo.repositories.IssueRepository;
import com.example.demo.repositories.StudentRepository;
import com.example.demo.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/fine")
public class FineController {

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private BookRepository bookRepository;

    // GET /fine
    @GetMapping
    public String showFines(Model model) {
        List<Issue> issues = issueRepository.findAll();
        List<FineDTO> fines = new ArrayList<>();

        int allowedDays = 7;      // free days
        double perDayFine = 10.0; // ₹10 per day

        for (Issue issue : issues) {
            if (issue.getReturnDate() != null && issue.getIssueDate() != null) {
                long totalDays = ChronoUnit.DAYS.between(issue.getIssueDate(), issue.getReturnDate());
                long lateDays = totalDays - allowedDays;
                double amount = (lateDays > 0) ? lateDays * perDayFine : 0.0;

                String studentName = studentRepository.findById(issue.getStudentId())
                        .map(Student::getName).orElse("Unknown Student");
                String bookTitle = bookRepository.findById(issue.getBookId())
                        .map(Book::getTitle).orElse("Unknown Book");

                fines.add(new FineDTO(issue.getId(), studentName, bookTitle, amount));
            }
        }

        model.addAttribute("fines", fines);
        return "fine"; // templates/fine.html
    }
}
