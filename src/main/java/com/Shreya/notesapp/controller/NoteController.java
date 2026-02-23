package com.Shreya.notesapp.controller;

import com.Shreya.notesapp.dto.NoteDTO;
import com.Shreya.notesapp.entity.Note;
import com.Shreya.notesapp.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {
    @Autowired
    private NoteService noteService;

    @PostMapping
    public NoteDTO createNote(@RequestBody NoteDTO noteDTO){
        return noteService.saveNote(noteDTO);
    }

    @GetMapping
    public List<NoteDTO> getAllNotes(){
        return noteService.getAll();
    }

    @GetMapping("/{id}")
    public NoteDTO getNoteById(@PathVariable Long id){
        return noteService.getNoteById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
         noteService.deleteNote(id);
    }
}
