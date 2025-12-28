package com.example.demo.model;

import com.example.demo.model.Lekcija;

import java.time.LocalDate;
import java.util.List;

public class ExamDTO {  //exam dto
    public String naziv;
    public int brojLekcija;
    public LocalDate examDate;
    public String status;
    public Long userId;
    public List<Lekcija> lekcije;
}

