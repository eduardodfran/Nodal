package com.example.nodal.data.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * Entity representing a Kanban Card
 * Belongs to a KanbanBoard and has a column status
 */
@Entity(tableName = "kanban_cards")
public class KanbanCard {
    
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    private long kanbanBoardId;
    private String title;
    private String description;
    
    // Column status: TODO, DOING, DONE
    private String columnStatus;
    
    private int position; // For ordering within a column
    
    private long createdAt;
    private long updatedAt;
    
    // Column status constants
    public static final String COLUMN_TODO = "TODO";
    public static final String COLUMN_DOING = "DOING";
    public static final String COLUMN_DONE = "DONE";
    
    // Constructors
    public KanbanCard() {
        this.columnStatus = COLUMN_TODO;
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }
    
    @Ignore
    public KanbanCard(long kanbanBoardId, String title, String description, String columnStatus, int position) {
        this.kanbanBoardId = kanbanBoardId;
        this.title = title;
        this.description = description;
        this.columnStatus = columnStatus;
        this.position = position;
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
    
    public long getKanbanBoardId() {
        return kanbanBoardId;
    }
    
    public void setKanbanBoardId(long kanbanBoardId) {
        this.kanbanBoardId = kanbanBoardId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getColumnStatus() {
        return columnStatus;
    }
    
    public void setColumnStatus(String columnStatus) {
        this.columnStatus = columnStatus;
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
