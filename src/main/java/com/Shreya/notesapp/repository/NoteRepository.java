package com.Shreya.notesapp.repository;

import com.Shreya.notesapp.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note,Long> {

    List<Note> id(Long id);
}
