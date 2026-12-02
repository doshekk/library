package com.library;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class LibraryCsvReader {
    private static final String[] HEADER = {"issueNumber", "issueDate", "readerName",
            "readerCategory", "email", "issuedCopies"};

    private LibraryCsvReader() { }

    public static List<LibraryLoan> read() throws IOException, CsvException {
        InputStream input = LibraryCsvReader.class.getResourceAsStream("/library.csv");
        if (input == null) throw new IOException("Файл library.csv не знайдено");
        try (CSVReader reader = new CSVReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            String[] header = reader.readNext();
            if (!Arrays.equals(header, HEADER)) throw new IOException("Некоректні заголовки CSV");
            List<LibraryLoan> loans = new ArrayList<>();
            String[] row;
            int line = 1;
            while ((row = reader.readNext()) != null) {
                line++;
                if (row.length != HEADER.length) throw new IOException("Помилка CSV, запис " + line);
                loans.add(new LibraryLoan(row[0], row[1], row[2], row[3], row[4], row[5]));
            }
            return loans;
        }
    }
}
