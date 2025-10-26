package com.example.nodal.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nodal.data.model.TodoItem;

import java.util.List;

/**
 * Data Access Object for TodoItem operations
 */
@Dao
public interface TodoItemDao {
    
    @Insert
    long insert(TodoItem todoItem);
    
    @Update
    void update(TodoItem todoItem);
    
    @Delete
    void delete(TodoItem todoItem);
    
    @Query("SELECT * FROM todo_items WHERE id = :id")
    LiveData<TodoItem> getTodoItemById(long id);
    
    @Query("SELECT * FROM todo_items WHERE todoListId = :todoListId ORDER BY position ASC")
    LiveData<List<TodoItem>> getTodoItemsByListId(long todoListId);
    
    @Query("DELETE FROM todo_items WHERE id = :id")
    void deleteById(long id);
    
    @Query("DELETE FROM todo_items WHERE todoListId = :todoListId")
    void deleteByTodoListId(long todoListId);
}
