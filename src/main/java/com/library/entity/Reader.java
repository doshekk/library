package com.library.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "readers")
public class Reader {
    @Id
    @Column(name = "email", length = 100)
    private String email;
    @Column(name = "reader_name", nullable = false, length = 100)
    private String readerName;
    @Column(name = "category", nullable = false, length = 100)
    private String category;

    protected Reader() {}
    public Reader(String email, String readerName, String category) {
        this.email = email;
        this.readerName = readerName;
        this.category = category;
    }
    public String getEmail() { return email; }
}
