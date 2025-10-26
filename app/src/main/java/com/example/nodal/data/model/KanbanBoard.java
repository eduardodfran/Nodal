package com.example.nodal.data.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * Entity representing a Kanban Board
 * A container for kanban cards organized in columns
 */
@Entity(tableName = "kanban_boards")
public class KanbanBoard {
    
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    private String title;
    
    // Parent folder ID (0 or null means root level)
    private Long folderId;
    
    private long createdAt;
    private long updatedAt;
    
    // Constructors
    public KanbanBoard() {
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }
    
    @Ignore
    public KanbanBoard(String title, Long folderId) {
        this.title = title;
        this.folderId = folderId;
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
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public Long getFolderId() {
        return folderId;
    }
    
    public void setFolderId(Long folderId) {
        this.folderId = folderId;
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
