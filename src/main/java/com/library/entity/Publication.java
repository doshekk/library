package com.library.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "publications")
public class Publication {
    @Id
    @Column(name = "title", length = 100)
    private String title;
    @Column(name = "publication_year", nullable = false)
    private int publicationYear;

    protected Publication() {}
    public Publication(String title, int publicationYear) {
        this.title = title;
        this.publicationYear = publicationYear;
    }
    public String getTitle() { return title; }
}
