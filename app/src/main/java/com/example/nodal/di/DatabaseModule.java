package com.example.nodal.di;

import android.content.Context;

import com.example.nodal.data.dao.FolderDao;
import com.example.nodal.data.dao.KanbanBoardDao;
import com.example.nodal.data.dao.KanbanCardDao;
import com.example.nodal.data.dao.NoteDao;
import com.example.nodal.data.dao.TodoItemDao;
import com.example.nodal.data.dao.TodoListDao;
import com.example.nodal.data.database.AppDatabase;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

/**
 * Hilt module for providing database dependencies
 */
@Module
@InstallIn(SingletonComponent.class)
public class DatabaseModule {
    
    @Provides
    @Singleton
    public AppDatabase provideDatabase(@ApplicationContext Context context) {
        return AppDatabase.getInstance(context);
    }
    
    @Provides
    public FolderDao provideFolderDao(AppDatabase database) {
        return database.folderDao();
    }
    
    @Provides
    public NoteDao provideNoteDao(AppDatabase database) {
        return database.noteDao();
    }
    
    @Provides
    public TodoListDao provideTodoListDao(AppDatabase database) {
        return database.todoListDao();
    }
    
    @Provides
    public TodoItemDao provideTodoItemDao(AppDatabase database) {
        return database.todoItemDao();
    }
    
    @Provides
    public KanbanBoardDao provideKanbanBoardDao(AppDatabase database) {
        return database.kanbanBoardDao();
    }
    
    @Provides
    public KanbanCardDao provideKanbanCardDao(AppDatabase database) {
        return database.kanbanCardDao();
    }
}
