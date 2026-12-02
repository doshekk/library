package com.library.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "copies")
public class Copy {
    @Id
    @Column(name = "copy_id")
    private Integer copyId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "title", referencedColumnName = "title", nullable = false)
    private Publication publication;

    protected Copy() {}
    public Copy(Integer copyId, Publication publication) {
        this.copyId = copyId;
        this.publication = publication;
    }
    public Integer getCopyId() { return copyId; }
}
