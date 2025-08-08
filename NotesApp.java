import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/**
 * NotesApp - A simple text-based notes manager with file I/O
 * Features:
 * - Add new notes
 * - View all notes
 * - Delete notes
 * - Save notes to file
 * - Load notes from file
 */
public class NotesApp {
    private static final String NOTES_FILE = "notes.txt";
    private static List<String> notes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to Notes App ===");
        System.out.println("A simple text-based notes manager");
        
        // Load existing notes from file
        loadNotesFromFile();
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getValidChoice();
            
            switch (choice) {
                case 1:
                    addNote();
                    break;
                case 2:
                    viewAllNotes();
                    break;
                case 3:
                    deleteNote();
                    break;
                case 4:
                    saveNotesToFile();
                    break;
                case 5:
                    loadNotesFromFile();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using Notes App!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    /**
     * Display the main menu options
     */
    private static void displayMenu() {
        System.out.println("\n=== Notes App Menu ===");
        System.out.println("1. Add a new note");
        System.out.println("2. View all notes");
        System.out.println("3. Delete a note");
        System.out.println("4. Save notes to file");
        System.out.println("5. Load notes from file");
        System.out.println("6. Exit");
        System.out.print("Enter your choice (1-6): ");
    }

    /**
     * Get valid user input for menu choice
     */
    private static int getValidChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number (1-6): ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    /**
     * Add a new note to the list
     */
    private static void addNote() {
        scanner.nextLine(); // Consume newline
        System.out.print("Enter your note: ");
        String note = scanner.nextLine();
        
        if (!note.trim().isEmpty()) {
            notes.add(note);
            System.out.println("Note added successfully!");
        } else {
            System.out.println("Note cannot be empty!");
        }
    }

    /**
     * Display all notes with numbering
     */
    private static void viewAllNotes() {
        if (notes.isEmpty()) {
            System.out.println("No notes found.");
            return;
        }
        
        System.out.println("\n=== All Notes ===");
        for (int i = 0; i < notes.size(); i++) {
            System.out.println((i + 1) + ". " + notes.get(i));
        }
    }

    /**
     * Delete a note by index
     */
    private static void deleteNote() {
        if (notes.isEmpty()) {
            System.out.println("No notes to delete.");
            return;
        }
        
        viewAllNotes();
        System.out.print("Enter the number of the note to delete: ");
        
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number: ");
            scanner.next();
        }
        
        int noteIndex = scanner.nextInt() - 1;
        
        if (noteIndex >= 0 && noteIndex < notes.size()) {
            String deletedNote = notes.remove(noteIndex);
            System.out.println("Deleted note: " + deletedNote);
        } else {
            System.out.println("Invalid note number!");
        }
    }

    /**
     * Save all notes to file using FileWriter
     */
    private static void saveNotesToFile() {
        try (FileWriter fileWriter = new FileWriter(NOTES_FILE);
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {
            
            for (String note : notes) {
                bufferedWriter.write(note);
                bufferedWriter.newLine();
            }
            
            System.out.println("Notes saved to " + NOTES_FILE + " successfully!");
            
        } catch (IOException e) {
            System.err.println("Error saving notes to file: " + e.getMessage());
        }
    }

    /**
     * Load notes from file using FileReader
     */
    private static void loadNotesFromFile() {
        File file = new File(NOTES_FILE);
        if (!file.exists()) {
            System.out.println("No existing notes file found. Starting with empty notes.");
            return;
        }
        
        try (FileReader fileReader = new FileReader(NOTES_FILE);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            
            notes.clear(); // Clear existing notes
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    notes.add(line);
                }
            }
            
            System.out.println("Notes loaded from " + NOTES_FILE + " successfully!");
            System.out.println("Loaded " + notes.size() + " notes.");
            
        } catch (IOException e) {
            System.err.println("Error loading notes from file: " + e.getMessage());
        }
    }
}
