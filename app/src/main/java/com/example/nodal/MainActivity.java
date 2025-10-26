package com.example.nodal;

import android.os.Bundle;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nodal.ui.home.HomeAdapter;
import com.example.nodal.ui.home.HomeViewModel;

import dagger.hilt.android.AndroidEntryPoint;

/**
 * Main Activity - Entry point of the app
 * Uses Navigation Component with Hilt
 */
@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    private NavController navController;
    private DrawerLayout drawerLayout;
    private RecyclerView drawerRecyclerView;
    private HomeAdapter drawerAdapter;
    private HomeViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup Navigation
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        
        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();
        }
        
        // Setup Drawer
        setupDrawer();
    }
    
    private void setupDrawer() {
        drawerLayout = findViewById(R.id.drawer_layout);
        drawerRecyclerView = findViewById(R.id.drawer_recycler_view);
        
        // Setup RecyclerView for tree navigation
        drawerRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        drawerAdapter = new HomeAdapter();
        drawerRecyclerView.setAdapter(drawerAdapter);
        
        // Get ViewModel to load tree data
        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        
        // Observe tree data
        viewModel.getHomeItems().observe(this, items -> {
            drawerAdapter.setItems(items);
        });
        
        // Handle item clicks in drawer - navigate and close drawer
        drawerAdapter.setOnItemClickListener(item -> {
            // TODO: Navigate to the selected item
            drawerLayout.closeDrawers();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        if (navController != null) {
            return navController.navigateUp() || super.onSupportNavigateUp();
        }
        return super.onSupportNavigateUp();
    }
}
