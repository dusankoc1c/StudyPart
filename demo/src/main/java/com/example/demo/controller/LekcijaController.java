package com.example.demo.controller;

import com.example.demo.model.Exam;
import com.example.demo.model.Lekcija;
import com.example.demo.repository.ExamRepository;
import com.example.demo.repository.LekcijaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;  // lekcija kontroler

@RestController
@RequestMapping("/api/lekcije")
@CrossOrigin(origins = "*")

public class LekcijaController {

    @Autowired
    private LekcijaRepository lekcijaRepository;

    @Autowired
    private ExamRepository examRepository;


    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Lekcija updated){
        Lekcija lekcija = lekcijaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lekcija nije pronadjenja"));
        lekcija.setStatus(updated.getStatus());
        lekcijaRepository.save(lekcija);

        return ResponseEntity.ok("Status azuriran");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLection(@PathVariable Long id){
        Optional<Lekcija> lekcijaOpt = lekcijaRepository.findById(id);
        if(lekcijaOpt.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No lection found");
        }

        Lekcija lekcija = lekcijaOpt.get();
        Exam exam = lekcija.getExam();

        exam.setBrojLekcija(exam.getBrojLekcija() - 1);
        examRepository.save(exam);

        lekcijaRepository.deleteById(id);
        return ResponseEntity.ok("Lection deleted");
    }
}
