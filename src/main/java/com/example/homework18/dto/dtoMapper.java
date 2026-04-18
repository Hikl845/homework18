package com.example.homework18.dto;

import com.example.homework18.entity.Note;

public class dtoMapper {

    public static Note fromDto(dtoRequest request){
        Note note = new Note();
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        return note;
    }

    public static dtoResponse toDto(Note note){
        dtoResponse response = new dtoResponse();
        response.setId(note.getId());
        response.setContent(note.getContent());
        response.setTitle(note.getTitle());
        return response;
    }
}
