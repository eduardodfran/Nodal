package com.example.nodal.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nodal.data.model.Folder;

import java.util.List;

/**
 * Data Access Object for Folder operations
 */
@Dao
public interface FolderDao {
    
    @Insert
    long insert(Folder folder);
    
    @Update
    void update(Folder folder);
    
    @Delete
    void delete(Folder folder);
    
    @Query("SELECT * FROM folders WHERE id = :id")
    LiveData<Folder> getFolderById(long id);
    
    @Query("SELECT * FROM folders WHERE parentId IS NULL OR parentId = 0 ORDER BY name ASC")
    LiveData<List<Folder>> getRootFolders();
    
    @Query("SELECT * FROM folders WHERE parentId = :parentId ORDER BY name ASC")
    LiveData<List<Folder>> getFoldersByParentId(long parentId);
    
    @Query("SELECT * FROM folders ORDER BY name ASC")
    LiveData<List<Folder>> getAllFolders();
    
    @Query("DELETE FROM folders WHERE id = :id")
    void deleteById(long id);
}
