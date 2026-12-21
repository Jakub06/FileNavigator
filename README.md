# File Navigator

A lightweight desktop file browser built with Java Swing.

## Features

- **Directory Navigation:** Browse folders with a double-click and move up the directory tree via `[..]`.
- **Root Drive Switching:** Quickly switch between available system drives/roots using the side panel.
- **Smart Sorting:** Lists directories before files, sorted alphabetically (case-insensitive).
- **File Details:** Displays the selected item's name, size in bytes (for files), and last modified timestamp (`yyyy-MM-dd HH:mm:ss`) in the bottom status bar.
- **Session Persistence:** Automatically saves the last visited directory to `nav.ser` on exit and restores it on the next launch (defaults to the current working directory if unavailable).

## Project Structure

```text
src/
├── Main.java         # Application entry point
├── MainWindow.java   # Swing GUI, layout, and event handling
├── FileHelper.java   # File sorting and metadata formatting
└── AppState.java     # Serialization/deserialization of the last opened directory
```

## Requirements

- Java Development Kit (JDK) 8 or higher

## How to Run

### Option 1: IntelliJ IDEA
1. Clone the repository:
   ```bash
   git clone [https://github.com/Jakub06/FileNavigator.git](https://github.com/Jakub06/FileNavigator.git)
   ```
2. Open the project folder in IntelliJ IDEA.
3. Run `src/Main.java`.

### Option 2: Command Line
```bash
git clone [https://github.com/Jakub06/FileNavigator.git](https://github.com/Jakub06/FileNavigator.git)
cd FileNavigator
javac -d out src/*.java
java -cp out Main
```

## Notes

Closing the application creates a local `nav.ser` file in the working directory to remember the last opened folder.
