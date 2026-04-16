package com.example.homework18.service;

import com.example.homework18.entity.Note;
import com.example.homework18.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService {

private final NoteRepository repository;

public Note create(Note note){
    return repository.save(note);
}

public Note getById(Long id){
    return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Note not found"));
}

public List<Note> getAll(){
    return repository.findAll();
}

public Note update(Long id, Note updated){
    Note note = getById(id);
    note.setTitle(updated.getTitle());
    note.setContent(updated.getContent());
    return repository.save(note);
}

public void delete(Long id){
    repository.deleteById(id);
}
}
