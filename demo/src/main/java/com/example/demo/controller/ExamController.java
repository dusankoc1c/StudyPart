package com.example.demo.controller;

import com.example.demo.model.Exam;
import com.example.demo.model.ExamDTO;
import com.example.demo.model.Lekcija;
import com.example.demo.model.User;
import com.example.demo.repository.ExamRepository;
import com.example.demo.repository.LekcijaRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5500")
@RestController
@RequestMapping("/api/exams")
public class ExamController {   // exam controll
    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private LekcijaRepository lekcijaRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public Exam addExam(@RequestBody ExamDTO dto){
        User user = userRepository.findById(dto.userId)
                .orElseThrow(() -> new RuntimeException("Korisnik ne postoji"));

        Exam exam = new Exam();
        exam.setNaziv(dto.naziv);
        exam.setBrojLekcija(dto.brojLekcija);
        exam.setExamDate(dto.examDate);
        exam.setStatus(dto.status);
        exam.setUser(user);
        // Poveži lekcije sa ispitom
        for (Lekcija l : dto.lekcije) {
            l.setExam(exam); // ključni deo!
        }

        exam.setLekcije(dto.lekcije);


        return examRepository.save(exam);
    }

    @PostMapping("/{examId}/lekcije")
    public ResponseEntity<?> addLessonToExam(@PathVariable Long examId, @RequestBody Lekcija lekcija ){
        Exam exam = examRepository.findById(examId).orElseThrow(() -> new RuntimeException("Exam not found"));
        lekcija.setExam(exam);

        Lekcija saved = lekcijaRepository.save(lekcija);

        return ResponseEntity.ok(lekcija);
    }

    @GetMapping("/{userId}")
    public List<Exam> getExams(@PathVariable Long userId){
        return examRepository.findByUserId(userId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExam(@PathVariable Long id) {
        if(examRepository.existsById(id)){
            examRepository.deleteById(id);
            return ResponseEntity.ok("Exam deleted");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Exam not found unnder given ID");
        }
    }

}
