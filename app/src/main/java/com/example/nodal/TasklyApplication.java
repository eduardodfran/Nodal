package com.example.nodal;

import android.app.Application;

import dagger.hilt.android.HiltAndroidApp;

/**
 * Application class for Taskly
 * Required for Hilt dependency injection
 */
@HiltAndroidApp
public class TasklyApplication extends Application {
    
    @Override
    public void onCreate() {
        super.onCreate();
        // Application initialization code here
    }
}
