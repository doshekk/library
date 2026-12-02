package com.library;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "loans")
public class LibraryLoan {
    @Id
    private String id;
    private String issueNumber;
    private String issueDate;
    private String readerName;
    private String readerCategory;
    private String email;
    private String issuedCopies;

    public LibraryLoan() { }

    public LibraryLoan(String issueNumber, String issueDate, String readerName,
                       String readerCategory, String email, String issuedCopies) {
        this.issueNumber = issueNumber;
        this.issueDate = issueDate;
        this.readerName = readerName;
        this.readerCategory = readerCategory;
        this.email = email;
        this.issuedCopies = issuedCopies;
    }

    public String getId() { return id; }
    public String getIssueNumber() { return issueNumber; }
    public String getIssueDate() { return issueDate; }
    public String getReaderName() { return readerName; }
    public String getReaderCategory() { return readerCategory; }
    public String getEmail() { return email; }
    public String getIssuedCopies() { return issuedCopies; }

    @Override
    public String toString() {
        return "Видача №" + issueNumber + " | Дата: " + issueDate
                + " | Читач: " + readerName + " | Категорія: " + readerCategory
                + " | Email: " + email + " | Примірники: " + issuedCopies
                + " | _id: " + id;
    }
}
