# Nodal - Android App Project

## Overview
Nodal is a simple productivity app inspired by Notion and Trello.  
Users can create folders, notes, to-do lists, and kanban boards — all organized inside a folder structure.  
The goal is to build a clean, modern, and unique-looking app using Java and Android Studio.

## Tech Stack
- Language: Java  
- Architecture: MVVM  
- Database: Room (local)  
- UI: XML layouts (Material 3 style)  
- Navigation: Jetpack Navigation  
- Dependency Injection: Hilt (optional)

## Pages / Screens
1. Home Page – shows folders and files  
2. Folder Page – shows contents of a selected folder  
3. Note Page – create and edit text notes  
4. To-Do Page – list of tasks with checkboxes  
5. Kanban Page – tasks divided into columns (To Do, Doing, Done)  
6. Search Page (optional) – find items by name  
7. Settings Page (optional) – theme and basic preferences  

## Design Guide
- Keep the UI modern, clean, and easy to use.  
- Inspired by **Nothing Phone’s design** — minimal, smooth, with a futuristic look.  
- Use good spacing, readable text, and soft animations.  
- Use different font sizes and weights for a professional feel.  
- Prefer white or dark gray backgrounds with simple accent colors.  
- Avoid clutter and unnecessary elements.  
- Make it like it is designed by a top-tier design team.

## Build Order (Feature Branches)
1. Core setup (Room, ViewModel, Navigation)  
2. Home page  
3. Folder page  
4. Note page  
5. To-Do page  
6. Kanban page  
7. Final polish (UI cleanup, settings, search)

## Coding Guidelines
- Follow MVVM structure.  
- Use Room for data storage.  
- Each feature should have its own ViewModel.  
- Write clean, readable Java code with comments.  
- Use Material 3 components and consistent colors.  
- Each screen should be simple but functional before moving on.

## Goal
Make a working Android app that looks good and runs smoothly.  
Focus on functionality first, then polish the UI.  
Push each feature to GitHub one at a time as a separate branch.
