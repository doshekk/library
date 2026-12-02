package com.library;

import com.library.dto.LibraryInfoDTO;
import com.library.entity.*;
import org.hibernate.Session;
import java.time.LocalDate;
import java.util.List;

final class SeedData {
    private SeedData() {}

    // Додаємо відсутні записи; наявні дані не перезаписуємо.
    static void insertMissing(Session s) {
        reader(s, "olena.petrenko@example.org", "Олена Петренко", "Студент");
        reader(s, "ihor.melnyk@example.org", "Ігор Мельник", "Викладач");
        reader(s, "nataliia.bondar@example.org", "Наталія Бондар", "Містянин");
        publication(s, "Основи алгоритмізації", 2023);
        publication(s, "Бази даних: практикум", 2024);
        publication(s, "Архітектура комп’ютера", 2025);
        publication(s, "Історія Черкащини", 2021);
        copy(s, 3101, "Основи алгоритмізації");
        copy(s, 3102, "Бази даних: практикум");
        copy(s, 3104, "Архітектура комп’ютера");
        copy(s, 3103, "Історія Черкащини");
        loan(s, 101, "2026-09-02", "olena.petrenko@example.org");
        loan(s, 102, "2026-09-03", "ihor.melnyk@example.org");
        loan(s, 103, "2026-09-05", "olena.petrenko@example.org");
        loan(s, 104, "2026-09-07", "nataliia.bondar@example.org");
        loan(s, 105, "2026-09-09", "ihor.melnyk@example.org");
        loan(s, 106, "2026-09-19", "olena.petrenko@example.org");
        loan(s, 107, "2026-09-29", "ihor.melnyk@example.org");
        loan(s, 108, "2026-10-09", "olena.petrenko@example.org");
        loan(s, 109, "2026-10-19", "nataliia.bondar@example.org");
        loan(s, 110, "2026-10-29", "ihor.melnyk@example.org");
        loan(s, 111, "2026-11-08", "olena.petrenko@example.org");
        loan(s, 112, "2026-11-18", "ihor.melnyk@example.org");
        item(s, 101, 3101, "2026-09-16");
        item(s, 101, 3102, "2026-09-16");
        item(s, 101, 3104, "2026-09-24");
        item(s, 102, 3102, "2026-09-24");
        item(s, 102, 3103, "2026-09-24");
        item(s, 103, 3101, "2026-09-19");
        item(s, 103, 3104, "2026-09-19");
        item(s, 104, 3103, "2026-09-21");
        item(s, 104, 3104, "2026-09-21");
        item(s, 105, 3101, "2026-09-30");
        item(s, 105, 3103, "2026-09-30");
        item(s, 106, 3101, "2026-10-03");
        item(s, 106, 3102, "2026-10-03");
        item(s, 106, 3104, "2026-10-11");
        item(s, 107, 3102, "2026-10-20");
        item(s, 107, 3103, "2026-10-20");
        item(s, 108, 3101, "2026-10-23");
        item(s, 108, 3104, "2026-10-23");
        item(s, 109, 3103, "2026-11-02");
        item(s, 109, 3104, "2026-11-02");
        item(s, 110, 3101, "2026-11-19");
        item(s, 110, 3103, "2026-11-19");
        item(s, 111, 3101, "2026-11-22");
        item(s, 111, 3102, "2026-11-22");
        item(s, 111, 3104, "2026-11-30");
        item(s, 112, 3102, "2026-12-09");
        item(s, 112, 3103, "2026-12-09");
    }

    private static void reader(Session s, String email, String name, String category) {
        if (s.find(Reader.class, email) == null) s.persist(new Reader(email, name, category));
    }
    private static void publication(Session s, String title, int year) {
        if (s.find(Publication.class, title) == null) s.persist(new Publication(title, year));
    }
    private static void copy(Session s, int id, String title) {
        if (s.find(Copy.class, id) == null)
            s.persist(new Copy(id, s.getReference(Publication.class, title)));
    }
    private static void loan(Session s, int id, String date, String email) {
        if (s.find(Loan.class, id) == null)
            s.persist(new Loan(id, LocalDate.parse(date), s.getReference(Reader.class, email)));
    }
    private static void item(Session s, int loan, int copy, String date) {
        if (s.find(LoanItem.class, new LoanItemId(loan, copy)) == null)
            s.persist(new LoanItem(s.getReference(Loan.class, loan),
                    s.getReference(Copy.class, copy), LocalDate.parse(date)));
    }

    static List<LibraryInfoDTO> expectedRows() {
        return List.of(
            new LibraryInfoDTO(101, LocalDate.parse("2026-09-02"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3101, "Основи алгоритмізації", 2023, LocalDate.parse("2026-09-16")),
            new LibraryInfoDTO(101, LocalDate.parse("2026-09-02"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3102, "Бази даних: практикум", 2024, LocalDate.parse("2026-09-16")),
            new LibraryInfoDTO(101, LocalDate.parse("2026-09-02"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3104, "Архітектура комп’ютера", 2025, LocalDate.parse("2026-09-24")),
            new LibraryInfoDTO(102, LocalDate.parse("2026-09-03"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3102, "Бази даних: практикум", 2024, LocalDate.parse("2026-09-24")),
            new LibraryInfoDTO(102, LocalDate.parse("2026-09-03"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3103, "Історія Черкащини", 2021, LocalDate.parse("2026-09-24")),
            new LibraryInfoDTO(103, LocalDate.parse("2026-09-05"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3101, "Основи алгоритмізації", 2023, LocalDate.parse("2026-09-19")),
            new LibraryInfoDTO(103, LocalDate.parse("2026-09-05"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3104, "Архітектура комп’ютера", 2025, LocalDate.parse("2026-09-19")),
            new LibraryInfoDTO(104, LocalDate.parse("2026-09-07"), "Наталія Бондар", "Містянин", "nataliia.bondar@example.org", 3103, "Історія Черкащини", 2021, LocalDate.parse("2026-09-21")),
            new LibraryInfoDTO(104, LocalDate.parse("2026-09-07"), "Наталія Бондар", "Містянин", "nataliia.bondar@example.org", 3104, "Архітектура комп’ютера", 2025, LocalDate.parse("2026-09-21")),
            new LibraryInfoDTO(105, LocalDate.parse("2026-09-09"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3101, "Основи алгоритмізації", 2023, LocalDate.parse("2026-09-30")),
            new LibraryInfoDTO(105, LocalDate.parse("2026-09-09"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3103, "Історія Черкащини", 2021, LocalDate.parse("2026-09-30")),
            new LibraryInfoDTO(106, LocalDate.parse("2026-09-19"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3101, "Основи алгоритмізації", 2023, LocalDate.parse("2026-10-03")),
            new LibraryInfoDTO(106, LocalDate.parse("2026-09-19"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3102, "Бази даних: практикум", 2024, LocalDate.parse("2026-10-03")),
            new LibraryInfoDTO(106, LocalDate.parse("2026-09-19"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3104, "Архітектура комп’ютера", 2025, LocalDate.parse("2026-10-11")),
            new LibraryInfoDTO(107, LocalDate.parse("2026-09-29"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3102, "Бази даних: практикум", 2024, LocalDate.parse("2026-10-20")),
            new LibraryInfoDTO(107, LocalDate.parse("2026-09-29"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3103, "Історія Черкащини", 2021, LocalDate.parse("2026-10-20")),
            new LibraryInfoDTO(108, LocalDate.parse("2026-10-09"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3101, "Основи алгоритмізації", 2023, LocalDate.parse("2026-10-23")),
            new LibraryInfoDTO(108, LocalDate.parse("2026-10-09"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3104, "Архітектура комп’ютера", 2025, LocalDate.parse("2026-10-23")),
            new LibraryInfoDTO(109, LocalDate.parse("2026-10-19"), "Наталія Бондар", "Містянин", "nataliia.bondar@example.org", 3103, "Історія Черкащини", 2021, LocalDate.parse("2026-11-02")),
            new LibraryInfoDTO(109, LocalDate.parse("2026-10-19"), "Наталія Бондар", "Містянин", "nataliia.bondar@example.org", 3104, "Архітектура комп’ютера", 2025, LocalDate.parse("2026-11-02")),
            new LibraryInfoDTO(110, LocalDate.parse("2026-10-29"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3101, "Основи алгоритмізації", 2023, LocalDate.parse("2026-11-19")),
            new LibraryInfoDTO(110, LocalDate.parse("2026-10-29"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3103, "Історія Черкащини", 2021, LocalDate.parse("2026-11-19")),
            new LibraryInfoDTO(111, LocalDate.parse("2026-11-08"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3101, "Основи алгоритмізації", 2023, LocalDate.parse("2026-11-22")),
            new LibraryInfoDTO(111, LocalDate.parse("2026-11-08"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3102, "Бази даних: практикум", 2024, LocalDate.parse("2026-11-22")),
            new LibraryInfoDTO(111, LocalDate.parse("2026-11-08"), "Олена Петренко", "Студент", "olena.petrenko@example.org", 3104, "Архітектура комп’ютера", 2025, LocalDate.parse("2026-11-30")),
            new LibraryInfoDTO(112, LocalDate.parse("2026-11-18"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3102, "Бази даних: практикум", 2024, LocalDate.parse("2026-12-09")),
            new LibraryInfoDTO(112, LocalDate.parse("2026-11-18"), "Ігор Мельник", "Викладач", "ihor.melnyk@example.org", 3103, "Історія Черкащини", 2021, LocalDate.parse("2026-12-09"))
        );
    }
}
