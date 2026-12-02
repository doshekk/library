package com.library;

import com.library.dto.LibraryInfoDTO;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.sql.*;
import java.util.List;
import java.util.logging.Logger;

public class MainApp {
    private static final Logger LOG = Logger.getLogger(MainApp.class.getName());
    private static final String QUERY = """
            select new com.library.dto.LibraryInfoDTO(
                l.loanId, l.issueDate, r.readerName, r.category, r.email,
                c.copyId, p.title, p.publicationYear, i.dueDate)
            from LoanItem i
            join i.loan l
            join l.reader r
            join i.copy c
            join c.publication p
            order by l.loanId, c.copyId
            """;

    public static void main(String[] args) throws SQLException {
        String password = System.getenv("DB_PASSWORD");
        if (password == null) {
            throw new IllegalStateException("Задайте змінну середовища DB_PASSWORD.");
        }
        Configuration cfg = new Configuration().configure();
        String url = System.getenv().getOrDefault("DB_URL", cfg.getProperty("hibernate.connection.url"));
        String user = System.getenv().getOrDefault("DB_USER", cfg.getProperty("hibernate.connection.username"));
        cfg.setProperty("hibernate.connection.url", url);
        cfg.setProperty("hibernate.connection.username", user);
        cfg.setProperty("hibernate.connection.password", password);
        ensureDatabase(url, user, password);

        try (SessionFactory factory = cfg.buildSessionFactory(); Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();
            List<LibraryInfoDTO> result;
            try {
                SeedData.insertMissing(session);
                session.flush();
                result = session.createQuery(QUERY, LibraryInfoDTO.class).getResultList();
                if (!result.equals(SeedData.expectedRows())) {
                    throw new IllegalStateException("Дані не збігаються з 27 рядками завдання. " +
                            "Перевірте існуючу БД або використайте окрему порожню навчальну БД.");
                }
                tx.commit();
            } catch (RuntimeException ex) {
                if (tx.isActive()) tx.rollback();
                throw ex;
            }
            LOG.info("Номер видачі | Дата видачі | Читач | Категорія | Email | " +
                    "Примірник | Назва видання | Рік | Повернути до");
            result.forEach(row -> LOG.info(row.toString()));
            LOG.info("Кількість рядків: " + result.size() + "; усі значення відповідають завданню.");
        }
    }

    // Hibernate створює таблиці, але не саму базу PostgreSQL.
    private static void ensureDatabase(String url, String user, String password) throws SQLException {
        try (Connection ignored = DriverManager.getConnection(url, user, password)) {
            LOG.info("Підключення до існуючої БД успішне.");
            return;
        } catch (SQLException ex) {
            if (!"3D000".equals(ex.getSQLState())) throw ex;
        }
        // Підтримується звичайний JDBC URL: jdbc:postgresql://host:port/database
        int slash = url.lastIndexOf('/');
        String database = url.substring(slash + 1);
        if (!database.matches("[a-z_][a-z0-9_]{0,62}")) {
            throw new IllegalArgumentException("Непідтримувана назва БД у JDBC URL.");
        }
        String adminUrl = url.substring(0, slash + 1) + "postgres";
        try (Connection admin = DriverManager.getConnection(adminUrl, user, password);
             Statement st = admin.createStatement()) {
            st.executeUpdate("CREATE DATABASE " + database);
            LOG.info("Створено базу даних " + database);
        }
    }
}
