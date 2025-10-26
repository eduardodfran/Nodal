package com.example.nodal.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.nodal.data.dao.FolderDao;
import com.example.nodal.data.dao.KanbanBoardDao;
import com.example.nodal.data.dao.KanbanCardDao;
import com.example.nodal.data.dao.NoteDao;
import com.example.nodal.data.dao.TodoItemDao;
import com.example.nodal.data.dao.TodoListDao;
import com.example.nodal.data.model.Folder;
import com.example.nodal.data.model.KanbanBoard;
import com.example.nodal.data.model.KanbanCard;
import com.example.nodal.data.model.Note;
import com.example.nodal.data.model.TodoItem;
import com.example.nodal.data.model.TodoList;

/**
 * Room Database for Taskly app
 * Contains all entities and provides DAOs
 */
@Database(
    entities = {
        Folder.class,
        Note.class,
        TodoList.class,
        TodoItem.class,
        KanbanBoard.class,
        KanbanCard.class
    },
    version = 1,
    exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {
    
    private static volatile AppDatabase INSTANCE;
    private static final String DATABASE_NAME = "taskly_database";
    
    // Abstract methods to get DAOs
    public abstract FolderDao folderDao();
    public abstract NoteDao noteDao();
    public abstract TodoListDao todoListDao();
    public abstract TodoItemDao todoItemDao();
    public abstract KanbanBoardDao kanbanBoardDao();
    public abstract KanbanCardDao kanbanCardDao();
    
    /**
     * Get database instance (Singleton pattern)
     */
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                        context.getApplicationContext(),
                        AppDatabase.class,
                        DATABASE_NAME
                    )
                    .fallbackToDestructiveMigration()
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}
