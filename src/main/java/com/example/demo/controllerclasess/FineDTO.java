package com.example.demo.controllerclasess;

public class FineDTO {
    private Long issueId;
    private String studentName;
    private String bookTitle;
    private double amount;

    public FineDTO(Long issueId, String studentName, String bookTitle, double amount) {
        this.issueId = issueId;
        this.studentName = studentName;
        this.bookTitle = bookTitle;
        this.amount = amount;
    }

    public Long getIssueId() { return issueId; }
    public String getStudentName() { return studentName; }
    public String getBookTitle() { return bookTitle; }
    public double getAmount() { return amount; }
}
