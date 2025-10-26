# Build & Run Instructions

## ✅ Build Fix Applied

**Issue:** Hilt dependency conflict with JavaPoet  
**Fix:** Downgraded Hilt from 2.51 to 2.48 in `gradle/libs.versions.toml`

## 📦 How to Build

### Option 1: Android Studio (Recommended)

1. Open project in Android Studio
2. Wait for Gradle sync to complete
3. Click **Build > Make Project** or press `Ctrl+F9`
4. Click **Run** or press `Shift+F10`

### Option 2: Command Line

```bash
# Make sure JAVA_HOME is set to JDK 11 or higher
# On Windows PowerShell:
$env:JAVA_HOME = "C:\Path\To\Your\JDK"

# Clean and build
.\gradlew clean assembleDebug

# Install on device/emulator
.\gradlew installDebug
```

## 🎯 What You'll See

1. **Empty State** (first launch)

   - "Nothing here yet" message
   - "Tap + to create something" hint

2. **Create Button** (FAB at bottom-right)

   - Tap to see 4 options:
     - Folder
     - Note
     - To-Do List (not yet functional)
     - Kanban Board (not yet functional)

3. **Create a Folder**

   - Enter name → "Create"
   - Appears in list with folder icon

4. **Create a Note**

   - Enter title → "Create"
   - Appears in list with note icon

5. **Item Actions**
   - **Tap** - Opens item (navigation pending)
   - **Long press** - Delete confirmation
   - **More button** - Menu (Delete, Rename)

## 🐛 Known Limitations

- Clicking folders/notes doesn't navigate yet
- TodoList and KanbanBoard creation not implemented
- Rename not implemented
- No animations yet

## 📱 Minimum Requirements

- **Min SDK:** Android 10 (API 29)
- **Target SDK:** Android 36
- **Java:** 11+

---

**Status:** Core + Home Page ✅ Complete!  
**Next:** Folder Page → Note Page → Todo Page → Kanban Page → Polish
