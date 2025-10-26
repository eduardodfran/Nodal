package com.example.nodal.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nodal.data.model.TodoList;

import java.util.List;

/**
 * Data Access Object for TodoList operations
 */
@Dao
public interface TodoListDao {
    
    @Insert
    long insert(TodoList todoList);
    
    @Update
    void update(TodoList todoList);
    
    @Delete
    void delete(TodoList todoList);
    
    @Query("SELECT * FROM todo_lists WHERE id = :id")
    LiveData<TodoList> getTodoListById(long id);
    
    @Query("SELECT * FROM todo_lists WHERE folderId IS NULL OR folderId = 0 ORDER BY updatedAt DESC")
    LiveData<List<TodoList>> getRootTodoLists();
    
    @Query("SELECT * FROM todo_lists WHERE folderId = :folderId ORDER BY updatedAt DESC")
    LiveData<List<TodoList>> getTodoListsByFolderId(long folderId);
    
    @Query("SELECT * FROM todo_lists ORDER BY updatedAt DESC")
    LiveData<List<TodoList>> getAllTodoLists();
    
    @Query("DELETE FROM todo_lists WHERE id = :id")
    void deleteById(long id);
}
