package com.example.nodal.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nodal.R;
import com.example.nodal.data.model.ItemType;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Adapter for displaying home items (folders, notes, todos, kanban boards)
 */
public class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.HomeViewHolder> {
    
    private List<HomeItem> items = new ArrayList<>();
    private OnItemClickListener itemClickListener;
    private OnItemLongClickListener itemLongClickListener;
    private OnMoreClickListener moreClickListener;
    
    // Click listener interfaces
    public interface OnItemClickListener {
        void onItemClick(HomeItem item);
    }
    
    public interface OnItemLongClickListener {
        void onItemLongClick(HomeItem item);
    }
    
    public interface OnMoreClickListener {
        void onMoreClick(HomeItem item, View view);
    }
    
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.itemClickListener = listener;
    }
    
    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.itemLongClickListener = listener;
    }
    
    public void setOnMoreClickListener(OnMoreClickListener listener) {
        this.moreClickListener = listener;
    }
    
    public void setItems(List<HomeItem> items) {
        this.items = items;
        notifyDataSetChanged();
    }
    
    @NonNull
    @Override
    public HomeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_home_tree, parent, false);
        return new HomeViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull HomeViewHolder holder, int position) {
        HomeItem item = items.get(position);
        holder.bind(item);
    }
    
    @Override
    public int getItemCount() {
        return items.size();
    }
    
    class HomeViewHolder extends RecyclerView.ViewHolder {
        private TreeLineView treeLineView;
        private ImageView itemIcon;
        private TextView itemTitle;
        private TextView itemSubtitle;
        private ImageButton btnMore;
        
        public HomeViewHolder(@NonNull View itemView) {
            super(itemView);
            treeLineView = itemView.findViewById(R.id.treeLineView);
            itemIcon = itemView.findViewById(R.id.itemIcon);
            itemTitle = itemView.findViewById(R.id.itemTitle);
            itemSubtitle = itemView.findViewById(R.id.itemSubtitle);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
        
        public void bind(HomeItem item) {
            itemTitle.setText(item.getTitle());
            itemSubtitle.setText(item.getSubtitle());
            
            // Set tree line information
            treeLineView.setTreeInfo(item.getDepth(), item.isLastChild(), item.getAncestorIsLast());
            
            // Set icon based on item type
            int iconRes;
            switch (item.getType()) {
                case FOLDER:
                    iconRes = item.hasChildren() ? android.R.drawable.ic_menu_view : android.R.drawable.ic_menu_view;
                    break;
                case NOTE:
                    iconRes = android.R.drawable.ic_menu_edit;
                    break;
                case TODO:
                    iconRes = android.R.drawable.checkbox_on_background;
                    break;
                case KANBAN:
                    iconRes = android.R.drawable.ic_menu_agenda;
                    break;
                default:
                    iconRes = android.R.drawable.ic_menu_help;
            }
            itemIcon.setImageResource(iconRes);
            
            // Click listeners
            itemView.setOnClickListener(v -> {
                if (itemClickListener != null) {
                    itemClickListener.onItemClick(item);
                }
            });
            
            itemView.setOnLongClickListener(v -> {
                if (itemLongClickListener != null) {
                    itemLongClickListener.onItemLongClick(item);
                    return true;
                }
                return false;
            });
            
            btnMore.setOnClickListener(v -> {
                if (moreClickListener != null) {
                    moreClickListener.onMoreClick(item, v);
                }
            });
        }
    }
    
    /**
     * Helper method to format timestamp to relative time
     */
    public static String formatTimestamp(long timestamp) {
        long now = System.currentTimeMillis();
        long diff = now - timestamp;
        
        long seconds = diff / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        
        if (seconds < 60) {
            return "Just now";
        } else if (minutes < 60) {
            return minutes + (minutes == 1 ? " minute ago" : " minutes ago");
        } else if (hours < 24) {
            return hours + (hours == 1 ? " hour ago" : " hours ago");
        } else if (days < 7) {
            return days + (days == 1 ? " day ago" : " days ago");
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
            return sdf.format(new Date(timestamp));
        }
    }
}
