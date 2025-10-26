package com.example.nodal.ui.folder;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import dagger.hilt.android.AndroidEntryPoint;

/**
 * Folder Fragment - Shows contents of a specific folder
 */
@AndroidEntryPoint
public class FolderFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = new View(requireContext());
        view.setBackgroundColor(0xFFFFFFFF);
        return view;
    }
}
