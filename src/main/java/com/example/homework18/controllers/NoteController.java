package com.example.homework18.controllers;

import com.example.homework18.dto.Mapper;
import com.example.homework18.dto.NoteDtoRequest;
import com.example.homework18.dto.NoteDtoResponse;
import com.example.homework18.entity.Note;
import com.example.homework18.service.NoteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")

public class NoteController {
    private final NoteService service;

    public NoteController(NoteService service){
        this.service = service;
    }

    @PostMapping
    public NoteDtoResponse create(@RequestBody NoteDtoRequest req){
        Note note = Mapper.fromDto(req);
        Note saved = service.create(note);
        return Mapper.toDto(saved);
    }

    @GetMapping("/{id}")
    public NoteDtoResponse getById(@PathVariable Long id){
        Note note = service.getById(id);
        return Mapper.toDto(note);
    }

    @GetMapping
    public List<NoteDtoResponse> getAll() {
        return service.getAll()
                .stream()
                .map(Mapper::toDto)
                .toList();
    }

    @PutMapping("/{id}")
    public NoteDtoResponse update(@PathVariable Long id, @RequestBody NoteDtoRequest req){
        Note note = Mapper.fromDto(req);
        Note updated = service.update(id, note);
        return Mapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
