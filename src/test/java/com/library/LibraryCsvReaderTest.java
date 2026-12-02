package com.library;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LibraryCsvReaderTest {
    @Test
    void readsAllLoansAndCopies() throws Exception {
        List<LibraryLoan> loans = LibraryCsvReader.read();
        assertEquals(12, loans.size());
        assertEquals(27, loans.stream().mapToInt(l -> l.getIssuedCopies().split("; ").length).sum());
        assertEquals("101", loans.get(0).getIssueNumber());
        assertEquals("112", loans.get(11).getIssueNumber());
        assertEquals("Олена Петренко", loans.get(0).getReaderName());
        assertNull(loans.get(0).getId());
    }
}
