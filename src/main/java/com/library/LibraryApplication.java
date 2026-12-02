package com.library;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Sort;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LibraryApplication implements CommandLineRunner {
    private final LibraryLoanRepository repository;

    public LibraryApplication(LibraryLoanRepository repository) {
        this.repository = repository;
    }

    public static void main(String[] args) {
        try (ConfigurableApplicationContext context = SpringApplication.run(LibraryApplication.class, args)) {
            // Після завершення меню контекст і клієнт MongoDB закриваються.
        }
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        while (true) {
            System.out.println("\n1. Додати бібліотечні видачі з CSV-файлу");
            System.out.println("2. Переглянути всі бібліотечні видачі");
            System.out.println("3. Видалити всі бібліотечні видачі");
            System.out.println("4. Вихід");
            System.out.print("Введіть номер команди (1-4): ");
            System.out.flush();
            if (!scanner.hasNextLine()) return;
            String command = scanner.nextLine().trim();
            System.out.println("Команда: " + command);
            try {
                switch (command) {
                    case "1" -> addLoansFromCsv();
                    case "2" -> viewAllLoans();
                    case "3" -> deleteAllLoans();
                    case "4" -> { System.out.println("Роботу завершено."); return; }
                    default -> System.out.println("Некоректна команда. Спробуйте ще раз.");
                }
            } catch (Exception e) {
                System.err.println("Помилка виконання команди: " + e.getMessage());
                e.printStackTrace(System.err);
            }
        }
    }

    private void addLoansFromCsv() throws Exception {
        List<LibraryLoan> loans = LibraryCsvReader.read();
        repository.saveAll(loans);
        System.out.println("Додано документів: " + loans.size());
        System.out.println("Усього документів: " + repository.count());
    }

    private void viewAllLoans() {
        List<LibraryLoan> loans = repository.findAll(Sort.by("issueNumber"));
        System.out.println("Знайдено документів: " + loans.size());
        loans.forEach(System.out::println);
    }

    private void deleteAllLoans() {
        repository.deleteAll();
        System.out.println("Усі видачі видалено. Усього документів: " + repository.count());
    }
}
