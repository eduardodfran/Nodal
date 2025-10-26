package com.example.nodal.data.repository;

import androidx.lifecycle.LiveData;

import com.example.nodal.data.dao.NoteDao;
import com.example.nodal.data.model.Note;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Repository for Note data operations
 */
@Singleton
public class NoteRepository {
    
    private final NoteDao noteDao;
    private final ExecutorService executorService;
    
    @Inject
    public NoteRepository(NoteDao noteDao) {
        this.noteDao = noteDao;
        this.executorService = Executors.newSingleThreadExecutor();
    }
    
    public void insert(Note note, OnCompleteListener<Long> listener) {
        executorService.execute(() -> {
            long id = noteDao.insert(note);
            if (listener != null) {
                listener.onComplete(id);
            }
        });
    }
    
    public void update(Note note) {
        executorService.execute(() -> noteDao.update(note));
    }
    
    public void delete(Note note) {
        executorService.execute(() -> noteDao.delete(note));
    }
    
    public void deleteById(long id) {
        executorService.execute(() -> noteDao.deleteById(id));
    }
    
    public LiveData<Note> getNoteById(long id) {
        return noteDao.getNoteById(id);
    }
    
    public LiveData<List<Note>> getRootNotes() {
        return noteDao.getRootNotes();
    }
    
    public LiveData<List<Note>> getNotesByFolderId(long folderId) {
        return noteDao.getNotesByFolderId(folderId);
    }
    
    public LiveData<List<Note>> getAllNotes() {
        return noteDao.getAllNotes();
    }
    
    public LiveData<List<Note>> searchNotes(String query) {
        return noteDao.searchNotes(query);
    }
    
    public interface OnCompleteListener<T> {
        void onComplete(T result);
    }
}
