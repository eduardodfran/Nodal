package com.example.nodal.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;

import com.example.nodal.data.model.Folder;
import com.example.nodal.data.model.ItemType;
import com.example.nodal.data.model.KanbanBoard;
import com.example.nodal.data.model.Note;
import com.example.nodal.data.model.TodoList;
import com.example.nodal.data.repository.FolderRepository;
import com.example.nodal.data.repository.NoteRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

/**
 * ViewModel for Home Fragment
 * Manages data for the home screen showing root-level folders and files
 */
@HiltViewModel
public class HomeViewModel extends ViewModel {
    
    private final FolderRepository folderRepository;
    private final NoteRepository noteRepository;
    
    private final LiveData<List<Folder>> allFolders; // All folders, not just root
    private final LiveData<List<Note>> allNotes; // All notes, not just root
    
    // Combined items for display
    private final MediatorLiveData<List<HomeItem>> homeItems = new MediatorLiveData<>();
    
    @Inject
    public HomeViewModel(FolderRepository folderRepository, NoteRepository noteRepository) {
        this.folderRepository = folderRepository;
        this.noteRepository = noteRepository;
        
        // Load ALL folders and notes to build tree structure
        this.allFolders = folderRepository.getAllFolders();
        this.allNotes = noteRepository.getAllNotes();
        
        // Combine all data sources into one list
        homeItems.addSource(allFolders, folders -> combineItems());
        homeItems.addSource(allNotes, notes -> combineItems());
    }
    
    /**
     * Combines all items from different sources into a hierarchical tree structure
     */
    private void combineItems() {
        List<HomeItem> items = new ArrayList<>();
        
        List<Folder> folders = allFolders.getValue();
        List<Note> notes = allNotes.getValue();
        
        if (folders == null) folders = new ArrayList<>();
        if (notes == null) notes = new ArrayList<>();
        
        // Build folder hierarchy map for quick lookup
        Map<Long, List<Folder>> childFoldersMap = new HashMap<>();
        Map<Long, List<Note>> childNotesMap = new HashMap<>();
        
        // Group folders by parent
        for (Folder folder : folders) {
            Long parentId = folder.getParentId();
            if (!childFoldersMap.containsKey(parentId)) {
                childFoldersMap.put(parentId, new ArrayList<>());
            }
            childFoldersMap.get(parentId).add(folder);
        }
        
        // Group notes by parent folder
        for (Note note : notes) {
            Long parentId = note.getFolderId();
            if (!childNotesMap.containsKey(parentId)) {
                childNotesMap.put(parentId, new ArrayList<>());
            }
            childNotesMap.get(parentId).add(note);
        }
        
        // Build tree starting from root (null parent)
        buildTree(items, null, 0, childFoldersMap, childNotesMap);
        
        homeItems.setValue(items);
    }
    
    /**
     * Recursively builds the tree structure
     */
    private void buildTree(List<HomeItem> items, Long parentId, int depth,
                          Map<Long, List<Folder>> childFoldersMap,
                          Map<Long, List<Note>> childNotesMap) {
        buildTreeWithAncestors(items, parentId, depth, childFoldersMap, childNotesMap, new boolean[0]);
    }
    
    /**
     * Recursively builds the tree structure with ancestor tracking
     */
    private void buildTreeWithAncestors(List<HomeItem> items, Long parentId, int depth,
                          Map<Long, List<Folder>> childFoldersMap,
                          Map<Long, List<Note>> childNotesMap,
                          boolean[] ancestorIsLast) {
        
        List<Folder> childFolders = childFoldersMap.get(parentId);
        List<Note> childNotes = childNotesMap.get(parentId);
        
        int totalChildren = 0;
        if (childFolders != null) totalChildren += childFolders.size();
        if (childNotes != null) totalChildren += childNotes.size();
        
        int currentIndex = 0;
        
        // Add folders first
        if (childFolders != null) {
            for (Folder folder : childFolders) {
                currentIndex++;
                boolean isLast = (currentIndex == totalChildren);
                
                // Check if folder has any children
                boolean hasChildren = childFoldersMap.containsKey(folder.getId()) || 
                                    childNotesMap.containsKey(folder.getId());
                
                String subtitle = HomeAdapter.formatTimestamp(folder.getUpdatedAt());
                items.add(new HomeItem(
                    folder.getId(),
                    folder.getName(),
                    subtitle,
                    ItemType.FOLDER,
                    folder,
                    depth,
                    hasChildren,
                    isLast,
                    parentId,
                    ancestorIsLast
                ));
                
                // Create new ancestor array for children
                boolean[] childAncestorIsLast = new boolean[depth + 1];
                System.arraycopy(ancestorIsLast, 0, childAncestorIsLast, 0, ancestorIsLast.length);
                childAncestorIsLast[depth] = isLast;
                
                // Recursively add children
                buildTreeWithAncestors(items, folder.getId(), depth + 1, childFoldersMap, childNotesMap, childAncestorIsLast);
            }
        }
        
        // Add notes
        if (childNotes != null) {
            for (Note note : childNotes) {
                currentIndex++;
                boolean isLast = (currentIndex == totalChildren);
                
                String subtitle = HomeAdapter.formatTimestamp(note.getUpdatedAt());
                items.add(new HomeItem(
                    note.getId(),
                    note.getTitle(),
                    subtitle,
                    ItemType.NOTE,
                    note,
                    depth,
                    false, // Notes don't have children
                    isLast,
                    parentId,
                    ancestorIsLast
                ));
            }
        }
    }
    
    public LiveData<List<HomeItem>> getHomeItems() {
        return homeItems;
    }
    
    // Create methods
    public void createFolder(String name) {
        Folder folder = new Folder(name, null);
        folderRepository.insert(folder, null);
    }
    
    public void createNote(String title) {
        Note note = new Note(title, "", null);
        noteRepository.insert(note, null);
    }
    
    // Delete methods
    public void deleteItem(HomeItem item) {
        switch (item.getType()) {
            case FOLDER:
                folderRepository.delete(item.getDataAs(Folder.class));
                break;
            case NOTE:
                noteRepository.delete(item.getDataAs(Note.class));
                break;
            // TODO: Add cases for TODO and KANBAN
        }
    }
}
