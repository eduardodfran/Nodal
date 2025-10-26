package com.example.nodal.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nodal.data.model.KanbanCard;

import java.util.List;

/**
 * Data Access Object for KanbanCard operations
 */
@Dao
public interface KanbanCardDao {
    
    @Insert
    long insert(KanbanCard kanbanCard);
    
    @Update
    void update(KanbanCard kanbanCard);
    
    @Delete
    void delete(KanbanCard kanbanCard);
    
    @Query("SELECT * FROM kanban_cards WHERE id = :id")
    LiveData<KanbanCard> getKanbanCardById(long id);
    
    @Query("SELECT * FROM kanban_cards WHERE kanbanBoardId = :kanbanBoardId ORDER BY position ASC")
    LiveData<List<KanbanCard>> getKanbanCardsByBoardId(long kanbanBoardId);
    
    @Query("SELECT * FROM kanban_cards WHERE kanbanBoardId = :kanbanBoardId AND columnStatus = :columnStatus ORDER BY position ASC")
    LiveData<List<KanbanCard>> getKanbanCardsByBoardIdAndColumn(long kanbanBoardId, String columnStatus);
    
    @Query("DELETE FROM kanban_cards WHERE id = :id")
    void deleteById(long id);
    
    @Query("DELETE FROM kanban_cards WHERE kanbanBoardId = :kanbanBoardId")
    void deleteByKanbanBoardId(long kanbanBoardId);
}
