package com.Shreya.notesapp.service;

import com.Shreya.notesapp.dto.NoteDTO;
import com.Shreya.notesapp.entity.Note;
import com.Shreya.notesapp.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NoteService {
    @Autowired
    private NoteRepository noteRepository;

    public NoteDTO saveNote(NoteDTO noteDTO){
        Note note = new Note();
        note.setId(noteDTO.getId());
        note.setTitle(noteDTO.getTitle());
        note.setContent(noteDTO.getContent());

        Note savedNote = noteRepository.save(note);

        return new NoteDTO(savedNote.getId(),savedNote.getTitle(),savedNote.getContent());

    }

    public List<NoteDTO> getAll(){
       List<Note> notes = noteRepository.findAll();
       return notes.stream().map(note -> new NoteDTO(note.getId(),note.getTitle(),note.getContent())).collect(Collectors.toList());
    }

    public NoteDTO getNoteById(Long id){
        Note note = noteRepository.findById(id).orElseThrow(()-> new RuntimeException("not found"));
        return new NoteDTO(note.getId(),note.getTitle(),note.getContent());
    }

    public void deleteNote(Long id){
         noteRepository.deleteById(id);
    }
}
