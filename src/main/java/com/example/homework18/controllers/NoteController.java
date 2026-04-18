package com.example.homework18.controllers;

import com.example.homework18.dto.dtoMapper;
import com.example.homework18.dto.dtoRequest;
import com.example.homework18.dto.dtoResponse;
import com.example.homework18.entity.Note;
import com.example.homework18.service.NoteService;
import lombok.RequiredArgsConstructor;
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
    public dtoResponse create(@RequestBody dtoRequest req){
        Note note = dtoMapper.fromDto(req);
        Note saved = service.create(note);
        return dtoMapper.toDto(saved);
    }

    @GetMapping("/{id}")
    public dtoResponse getById(@PathVariable Long id){
        Note note = service.getById(id);
        return dtoMapper.toDto(note);
    }

    @GetMapping
    public List<dtoResponse> getAll() {
        return service.getAll()
                .stream()
                .map(dtoMapper::toDto)
                .toList();
    }
    
    @PutMapping("/{id}")
    public dtoResponse update(@PathVariable Long id, @RequestBody dtoRequest req){
        Note note = dtoMapper.fromDto(req);
        Note updated = service.update(id, note);
        return dtoMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
