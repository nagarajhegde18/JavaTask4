# Java Notes App - Task 4

A simple text-based notes manager with file I/O functionality using Java.

## Features

- **Add Notes**: Create and store new text notes
- **View Notes**: Display all saved notes with numbering
- **Delete Notes**: Remove specific notes by their number
- **Save to File**: Persist notes to `notes.txt` using FileWriter
- **Load from File**: Read existing notes from `notes.txt` using FileReader
- **Interactive Menu**: User-friendly console interface

## File I/O Implementation

The app demonstrates proper use of Java's file I/O classes:

- **FileWriter**: Used to write notes to `notes.txt`
- **FileReader**: Used to read notes from `notes.txt`
- **BufferedReader**: Wraps FileReader for efficient reading
- **BufferedWriter**: Wraps FileWriter for efficient writing

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) installed
- Terminal/Command Prompt

### Steps

1. **Compile the Java file:**
   ```bash
   javac NotesApp.java
   ```

2. **Run the application:**
   ```bash
   java NotesApp
   ```

## Usage

1. The app will start and automatically try to load existing notes from `notes.txt`
2. Use the menu options (1-6) to interact with the app:
   - **Option 1**: Add a new note
   - **Option 2**: View all current notes
   - **Option 3**: Delete a note by its number
   - **Option 4**: Save all notes to file
   - **Option 5**: Reload notes from file
   - **Option 6**: Exit the application

## File Structure

- `NotesApp.java` - Main application file
- `notes.txt` - Data file (created automatically when saving notes)
- `README.md` - This documentation file

## Example Session

```
=== Welcome to Notes App ===
A simple text-based notes manager
No existing notes file found. Starting with empty notes.

=== Notes App Menu ===
1. Add a new note
2. View all notes
3. Delete a note
4. Save notes to file
5. Load notes from file
6. Exit
Enter your choice (1-6): 1
Enter your note: Remember to buy groceries
Note added successfully!

=== Notes App Menu ===
1. Add a new note
2. View all notes
3. Delete a note
4. Save notes to file
5. Load notes from file
6. Exit
Enter your choice (1-6): 2

=== All Notes ===
1. Remember to buy groceries

=== Notes App Menu ===
1. Add a new note
2. View all notes
3. Delete a note
4. Save notes to file
5. Load notes from file
6. Exit
Enter your choice (1-6): 4
Notes saved to notes.txt successfully!
```

## Technical Details

- Uses `try-with-resources` for proper resource management
- Implements input validation for menu choices
- Handles file I/O exceptions gracefully
- Uses ArrayList for dynamic note storage
- Scanner for user input handling
