package com.library.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class LoanItemId implements Serializable {
    @Column(name = "loan_id")
    private Integer loanId;
    @Column(name = "copy_id")
    private Integer copyId;

    public LoanItemId() {}
    public LoanItemId(Integer loanId, Integer copyId) {
        this.loanId = loanId;
        this.copyId = copyId;
    }
    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof LoanItemId that)) return false;
        return Objects.equals(loanId, that.loanId) && Objects.equals(copyId, that.copyId);
    }
    @Override public int hashCode() { return Objects.hash(loanId, copyId); }
}
