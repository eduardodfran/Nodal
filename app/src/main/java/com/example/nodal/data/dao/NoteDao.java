package com.example.nodal.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nodal.data.model.Note;

import java.util.List;

/**
 * Data Access Object for Note operations
 */
@Dao
public interface NoteDao {
    
    @Insert
    long insert(Note note);
    
    @Update
    void update(Note note);
    
    @Delete
    void delete(Note note);
    
    @Query("SELECT * FROM notes WHERE id = :id")
    LiveData<Note> getNoteById(long id);
    
    @Query("SELECT * FROM notes WHERE folderId IS NULL OR folderId = 0 ORDER BY updatedAt DESC")
    LiveData<List<Note>> getRootNotes();
    
    @Query("SELECT * FROM notes WHERE folderId = :folderId ORDER BY updatedAt DESC")
    LiveData<List<Note>> getNotesByFolderId(long folderId);
    
    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    LiveData<List<Note>> getAllNotes();
    
    @Query("DELETE FROM notes WHERE id = :id")
    void deleteById(long id);
    
    @Query("SELECT * FROM notes WHERE title LIKE '%' || :searchQuery || '%' OR content LIKE '%' || :searchQuery || '%' ORDER BY updatedAt DESC")
    LiveData<List<Note>> searchNotes(String searchQuery);
}
