package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Note { // note public

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    @ManyToOne
    @JoinColumn(name = "lekcija_id")
    @JsonIgnore
    private Lekcija lekcija;

    public Note() {}

    public Note(String content, Lekcija lekcija) {
        this.content = content;
        this.lekcija = lekcija;
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Lekcija getLekcija() {
        return lekcija;
    }

    public void setLekcija(Lekcija lekcija) {
        this.lekcija = lekcija;
    }
}
