package com.example.demo.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "fines")
public class Fine {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long issueId;
	    private String studentName;
	    private String bookTitle;
	    private double amount;

	    // Getters & Setters
	    public Long getId() {
	        return id;
	    }
	    public void setId(Long id) {
	        this.id = id;
	    }

	    public Long getIssueId() {
	        return issueId;
	    }
	    public void setIssueId(Long issueId) {
	        this.issueId = issueId;
	    }

	    public String getStudentName() {
	        return studentName;
	    }
	    public void setStudentName(String studentName) {
	        this.studentName = studentName;
	    }

	    public String getBookTitle() {
	        return bookTitle;
	    }
	    public void setBookTitle(String bookTitle) {
	        this.bookTitle = bookTitle;
	    }

	    public double getAmount() {
	        return amount;
	    }
	    public void setAmount(double amount) {
	        this.amount = amount;
	    }
}
