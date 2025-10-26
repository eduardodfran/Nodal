package com.example.nodal.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nodal.data.model.KanbanBoard;

import java.util.List;

/**
 * Data Access Object for KanbanBoard operations
 */
@Dao
public interface KanbanBoardDao {
    
    @Insert
    long insert(KanbanBoard kanbanBoard);
    
    @Update
    void update(KanbanBoard kanbanBoard);
    
    @Delete
    void delete(KanbanBoard kanbanBoard);
    
    @Query("SELECT * FROM kanban_boards WHERE id = :id")
    LiveData<KanbanBoard> getKanbanBoardById(long id);
    
    @Query("SELECT * FROM kanban_boards WHERE folderId IS NULL OR folderId = 0 ORDER BY updatedAt DESC")
    LiveData<List<KanbanBoard>> getRootKanbanBoards();
    
    @Query("SELECT * FROM kanban_boards WHERE folderId = :folderId ORDER BY updatedAt DESC")
    LiveData<List<KanbanBoard>> getKanbanBoardsByFolderId(long folderId);
    
    @Query("SELECT * FROM kanban_boards ORDER BY updatedAt DESC")
    LiveData<List<KanbanBoard>> getAllKanbanBoards();
    
    @Query("DELETE FROM kanban_boards WHERE id = :id")
    void deleteById(long id);
}
