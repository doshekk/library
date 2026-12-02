package com.library.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "loans")
public class Loan {
    @Id
    @Column(name = "loan_id")
    private Integer loanId;
    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reader_email", referencedColumnName = "email", nullable = false)
    private Reader reader;

    protected Loan() {}
    public Loan(Integer loanId, LocalDate issueDate, Reader reader) {
        this.loanId = loanId;
        this.issueDate = issueDate;
        this.reader = reader;
    }
    public Integer getLoanId() { return loanId; }
}
