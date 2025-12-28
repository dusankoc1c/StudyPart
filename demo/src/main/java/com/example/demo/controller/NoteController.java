package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.repository.NoteRepository;
import com.example.demo.repository.LekcijaRepository;
import com.example.demo.model.Note;
import com.example.demo.model.Lekcija;
import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController { // note controler
    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private LekcijaRepository lekcijaRepository;

    @PostMapping("/add/{lekcijaId}")
    public Note addNote(@PathVariable Long lekcijaId, @RequestBody Note note){
        Lekcija lekcija = lekcijaRepository.findById(lekcijaId).orElseThrow(()-> new RuntimeException("Lekcija not found"));
        note.setLekcija(lekcija);
        return noteRepository.save(note);
    }

    @GetMapping("/byLesson/{lekcijaId}")
    public List<Note> getNotesByLesson(@PathVariable Long lekcijaId){
        return noteRepository.findAll().stream()
                .filter(n->n.getLekcija().getId().equals(lekcijaId))
                .toList();
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id){
        noteRepository.deleteById(id);
    }

}
