package com.example.nodal.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nodal.R;
import com.example.nodal.data.model.ItemType;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import dagger.hilt.android.AndroidEntryPoint;

/**
 * Home Fragment - Shows folders and files at root level
 */
@AndroidEntryPoint
public class HomeFragment extends Fragment {

    private HomeViewModel viewModel;
    private RecyclerView recyclerView;
    private HomeAdapter adapter;
    private LinearLayout emptyStateLayout;
    private ExtendedFloatingActionButton fabCreate;
    private MaterialToolbar toolbar;
    private DrawerLayout drawerLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        // Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        
        // Initialize views
        toolbar = view.findViewById(R.id.toolbar);
        recyclerView = view.findViewById(R.id.itemsRecyclerView);
        emptyStateLayout = view.findViewById(R.id.emptyStateLayout);
        fabCreate = view.findViewById(R.id.fabCreate);
        
        // Get drawer layout from activity
        drawerLayout = requireActivity().findViewById(R.id.drawer_layout);
        
        // Setup toolbar navigation click to open drawer
        toolbar.setNavigationOnClickListener(v -> {
            if (drawerLayout != null) {
                drawerLayout.open();
            }
        });
        
        // Setup RecyclerView
        setupRecyclerView();
        
        // Setup FAB
        fabCreate.setOnClickListener(v -> showCreateDialog());
        
        // Observe data
        observeData();
    }

    private void setupRecyclerView() {
        adapter = new HomeAdapter();
        recyclerView.setAdapter(adapter);
        
        // Item click - open the item
        adapter.setOnItemClickListener(item -> {
            // TODO: Navigate to appropriate screen based on item type
            // For now, just show a toast or log
        });
        
        // Long click - show delete confirmation
        adapter.setOnItemLongClickListener(item -> {
            showDeleteConfirmation(item);
        });
        
        // More button click - show popup menu
        adapter.setOnMoreClickListener((item, anchorView) -> {
            showItemMenu(item, anchorView);
        });
    }

    private void observeData() {
        viewModel.getHomeItems().observe(getViewLifecycleOwner(), items -> {
            if (items == null || items.isEmpty()) {
                emptyStateLayout.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                emptyStateLayout.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
                adapter.setItems(items);
            }
        });
    }

    private void showCreateDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_create_item, null);
        
        AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setView(dialogView)
                .create();
        
        // Setup click listeners for each button
        dialogView.findViewById(R.id.btnCreateFolder).setOnClickListener(v -> {
            dialog.dismiss();
            showCreateFolderDialog();
        });
        
        dialogView.findViewById(R.id.btnCreateNote).setOnClickListener(v -> {
            dialog.dismiss();
            showCreateNoteDialog();
        });
        
        dialogView.findViewById(R.id.btnCreateTodo).setOnClickListener(v -> {
            dialog.dismiss();
            // TODO: Implement create todo
        });
        
        dialogView.findViewById(R.id.btnCreateKanban).setOnClickListener(v -> {
            dialog.dismiss();
            // TODO: Implement create kanban
        });
        
        dialog.show();
    }

    private void showCreateFolderDialog() {
        EditText editText = new EditText(requireContext());
        editText.setHint("Folder name");
        editText.setPadding(60, 40, 60, 40);
        
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("New Folder")
                .setView(editText)
                .setPositiveButton("Create", (dialog, which) -> {
                    String name = editText.getText().toString().trim();
                    if (!name.isEmpty()) {
                        viewModel.createFolder(name);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showCreateNoteDialog() {
        EditText editText = new EditText(requireContext());
        editText.setHint("Note title");
        editText.setPadding(60, 40, 60, 40);
        
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("New Note")
                .setView(editText)
                .setPositiveButton("Create", (dialog, which) -> {
                    String title = editText.getText().toString().trim();
                    if (!title.isEmpty()) {
                        viewModel.createNote(title);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showItemMenu(HomeItem item, View anchorView) {
        PopupMenu popup = new PopupMenu(requireContext(), anchorView);
        popup.getMenu().add("Delete");
        popup.getMenu().add("Rename");
        
        popup.setOnMenuItemClickListener(menuItem -> {
            if (menuItem.getTitle().equals("Delete")) {
                showDeleteConfirmation(item);
                return true;
            } else if (menuItem.getTitle().equals("Rename")) {
                // TODO: Implement rename
                return true;
            }
            return false;
        });
        
        popup.show();
    }

    private void showDeleteConfirmation(HomeItem item) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Delete " + item.getTitle() + "?")
                .setMessage("This action cannot be undone.")
                .setPositiveButton("Delete", (dialog, which) -> {
                    viewModel.deleteItem(item);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
