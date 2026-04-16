package com.example.homework18.controllers;

import com.example.homework18.entity.Note;
import com.example.homework18.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {
    private final NoteService service;

    @PostMapping
    public Note create(@RequestBody Note note){
        return service.create(note);
    }

    @GetMapping("/{id}")
    public Note getById(@PathVariable Long id){
        return service.getById(id);
    }

    @GetMapping
    public List<Note> getAll(){
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Long id, @RequestBody Note note){
        return service.update(id, note);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
