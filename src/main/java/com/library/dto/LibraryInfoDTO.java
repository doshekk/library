package com.library.dto;

import java.time.LocalDate;

public record LibraryInfoDTO(Integer loanId, LocalDate issueDate, String readerName,
        String category, String email, Integer copyId, String title,
        int publicationYear, LocalDate dueDate) {
    @Override public String toString() {
        return String.join(" | ", loanId.toString(), issueDate.toString(), readerName,
                category, email, copyId.toString(), title,
                Integer.toString(publicationYear), dueDate.toString());
    }
}
