package com.example.nodal.ui.home;

import com.example.nodal.data.model.ItemType;

/**
 * Wrapper class to represent any item (folder, note, todo, kanban) in the home screen
 * with tree hierarchy information
 */
public class HomeItem {
    private long id;
    private String title;
    private String subtitle;
    private ItemType type;
    private Object data; // The actual entity (Folder, Note, etc.)
    private int depth; // Hierarchy depth (0 = root, 1 = first level, etc.)
    private boolean isExpanded; // For folders - are children visible?
    private boolean hasChildren; // Does this item have children?
    private boolean isLastChild; // Is this the last child of its parent?
    private Long parentId; // Parent folder ID (null for root items)
    private boolean[] ancestorIsLast; // Track which ancestors are last children (for tree lines)
    
    public HomeItem(long id, String title, String subtitle, ItemType type, Object data, 
                    int depth, boolean hasChildren, boolean isLastChild, Long parentId, boolean[] ancestorIsLast) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.type = type;
        this.data = data;
        this.depth = depth;
        this.hasChildren = hasChildren;
        this.isLastChild = isLastChild;
        this.parentId = parentId;
        this.ancestorIsLast = ancestorIsLast;
        this.isExpanded = true; // Expanded by default
    }
    
    // Original constructor for backward compatibility
    public HomeItem(long id, String title, String subtitle, ItemType type, Object data) {
        this(id, title, subtitle, type, data, 0, false, false, null, new boolean[0]);
    }
    
    public long getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getSubtitle() {
        return subtitle;
    }
    
    public ItemType getType() {
        return type;
    }
    
    public Object getData() {
        return data;
    }
    
    public <T> T getDataAs(Class<T> clazz) {
        return clazz.cast(data);
    }
    
    public int getDepth() {
        return depth;
    }
    
    public boolean isExpanded() {
        return isExpanded;
    }
    
    public void setExpanded(boolean expanded) {
        isExpanded = expanded;
    }
    
    public boolean hasChildren() {
        return hasChildren;
    }
    
    public boolean isLastChild() {
        return isLastChild;
    }
    
    public Long getParentId() {
        return parentId;
    }
    
    public boolean[] getAncestorIsLast() {
        return ancestorIsLast;
    }
}
