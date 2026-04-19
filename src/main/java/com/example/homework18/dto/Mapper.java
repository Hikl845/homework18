package com.example.homework18.dto;

import com.example.homework18.entity.Note;

public class Mapper {

    public static Note fromDto(NoteDtoRequest request){
        Note note = new Note();
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        return note;
    }

    public static NoteDtoResponse toDto(Note note){
        NoteDtoResponse response = new NoteDtoResponse();
        response.setId(note.getId());
        response.setContent(note.getContent());
        response.setTitle(note.getTitle());
        return response;
    }
}
