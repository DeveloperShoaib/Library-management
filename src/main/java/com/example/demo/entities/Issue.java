package com.example.demo.entities;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "issues")
public class Issue {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long studentId;
	    private Long bookId;
	    private LocalDate issueDate;
	    private LocalDate returnDate;

	    
	    public Long getId() {
	        return id;
	    }
	    public void setId(Long id) {
	        this.id = id;
	    }

	    public Long getStudentId() {
	        return studentId;
	    }
	    public void setStudentId(Long studentId) {
	        this.studentId = studentId;
	    }

	    public Long getBookId() {
	        return bookId;
	    }
	    public void setBookId(Long bookId) {
	        this.bookId = bookId;
	    }

	    public LocalDate getIssueDate() {
	        return issueDate;
	    }
	    public void setIssueDate(LocalDate issueDate) {
	        this.issueDate = issueDate;
	    }

	    public LocalDate getReturnDate() {
	        return returnDate;
	    }
	    public void setReturnDate(LocalDate returnDate) {
	        this.returnDate = returnDate;
	    }
}
