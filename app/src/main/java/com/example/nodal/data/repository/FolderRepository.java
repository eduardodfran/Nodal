package com.example.nodal.data.repository;

import androidx.lifecycle.LiveData;

import com.example.nodal.data.dao.FolderDao;
import com.example.nodal.data.model.Folder;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Repository for Folder data operations
 * Manages data from Room database
 */
@Singleton
public class FolderRepository {
    
    private final FolderDao folderDao;
    private final ExecutorService executorService;
    
    @Inject
    public FolderRepository(FolderDao folderDao) {
        this.folderDao = folderDao;
        this.executorService = Executors.newSingleThreadExecutor();
    }
    
    // Insert operations
    public void insert(Folder folder, OnCompleteListener<Long> listener) {
        executorService.execute(() -> {
            long id = folderDao.insert(folder);
            if (listener != null) {
                listener.onComplete(id);
            }
        });
    }
    
    // Update operations
    public void update(Folder folder) {
        executorService.execute(() -> folderDao.update(folder));
    }
    
    // Delete operations
    public void delete(Folder folder) {
        executorService.execute(() -> folderDao.delete(folder));
    }
    
    public void deleteById(long id) {
        executorService.execute(() -> folderDao.deleteById(id));
    }
    
    // Query operations
    public LiveData<Folder> getFolderById(long id) {
        return folderDao.getFolderById(id);
    }
    
    public LiveData<List<Folder>> getRootFolders() {
        return folderDao.getRootFolders();
    }
    
    public LiveData<List<Folder>> getFoldersByParentId(long parentId) {
        return folderDao.getFoldersByParentId(parentId);
    }
    
    public LiveData<List<Folder>> getAllFolders() {
        return folderDao.getAllFolders();
    }
    
    /**
     * Callback interface for async operations
     */
    public interface OnCompleteListener<T> {
        void onComplete(T result);
    }
}
