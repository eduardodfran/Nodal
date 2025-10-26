package com.example.nodal.data.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * Entity representing a single Todo Item
 * Belongs to a TodoList
 */
@Entity(tableName = "todo_items")
public class TodoItem {
    
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    private long todoListId;
    private String text;
    private boolean completed;
    private int position; // For ordering
    
    private long createdAt;
    private long updatedAt;
    
    // Constructors
    public TodoItem() {
        this.completed = false;
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }
    
    @Ignore
    public TodoItem(long todoListId, String text, int position) {
        this.todoListId = todoListId;
        this.text = text;
        this.position = position;
        this.completed = false;
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }
    
    // Getters and Setters
    public long getId() {
        return id;
    }
    
    public void setId(long id) {
        this.id = id;
    }
    
    public long getTodoListId() {
        return todoListId;
    }
    
    public void setTodoListId(long todoListId) {
        this.todoListId = todoListId;
    }
    
    public String getText() {
        return text;
    }
    
    public void setText(String text) {
        this.text = text;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public boolean isCompleted() {
        return completed;
    }
    
    public void setCompleted(boolean completed) {
        this.completed = completed;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public int getPosition() {
        return position;
    }
    
    public void setPosition(int position) {
        this.position = position;
    }
    
    public long getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }
    
    public long getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }
}
