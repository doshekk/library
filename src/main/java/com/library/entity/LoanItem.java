package com.library.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "loan_items")
public class LoanItem {
    @EmbeddedId
    private LoanItemId id;
    @MapsId("loanId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;
    @MapsId("copyId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "copy_id", nullable = false)
    private Copy copy;
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    protected LoanItem() {}
    public LoanItem(Loan loan, Copy copy, LocalDate dueDate) {
        this.id = new LoanItemId(loan.getLoanId(), copy.getCopyId());
        this.loan = loan;
        this.copy = copy;
        this.dueDate = dueDate;
    }
}
