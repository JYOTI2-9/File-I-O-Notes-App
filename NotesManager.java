package FileInputeOuputeNotesApp;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class NotesManager {

    private final String folderPath = ".";  // Current directory

    private String getFile(String category) {
        return folderPath + "/" + category + ".txt";
    }

    public void addNote(String category, String note) {
        try (FileWriter fw = new FileWriter(getFile(category), true)) {
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            fw.write("[" + time + "] " + note + "\n");
            System.out.println("✅ Note saved to category: " + category);
        } catch (IOException e) {
            System.out.println("❌ Error writing note.");
        }
    }

    public void listNotes(String category) {
        List<String> notes = readAll(category);
        if (notes.isEmpty()) System.out.println("📭 No notes in this category.");
        else for (int i = 0; i < notes.size(); i++)
            System.out.println((i + 1) + ". " + notes.get(i));
    }

    public void listCategories() {
        File dir = new File(folderPath);
        String[] files = dir.list((d, name) -> name.endsWith(".txt"));
        if (files == null || files.length == 0) {
            System.out.println("📁 No categories found.");
        } else {
            System.out.println("📂 Available categories:");
            for (String file : files) {
                System.out.println("- " + file.replace(".txt", ""));
            }
        }
    }

    public void showAllNotes() {
        File dir = new File(folderPath);
        String[] files = dir.list((d, name) -> name.endsWith(".txt"));
        
        if (files == null || files.length == 0) {
            System.out.println("📭 No categories or notes found.");
            return;
        }

        System.out.println("\n📒 All Notes in All Categories:\n");

        for (String fileName : files) {
            String category = fileName.replace(".txt", "");
            System.out.println("🔹 Category: " + category);
            listNotes(category);
            System.out.println(); // Spacer
        }
    }

    public void searchNotes(String category, String keyword) {
        List<String> notes = readAll(category);
        boolean found = false;
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i).toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println((i + 1) + ". " + notes.get(i));
                found = true;
            }
        }
        if (!found) System.out.println("🔍 No matching notes found.");
    }

    public void countNotes(String category) {
        List<String> notes = readAll(category);
        System.out.println("🧮 Total notes in '" + category + "': " + notes.size());
    }

    public void clearNotes(String category) {
        try (FileWriter fw = new FileWriter(getFile(category))) {
            System.out.println("🗑️ All notes cleared in '" + category + "'");
        } catch (IOException e) {
            System.out.println("❌ Error clearing notes.");
        }
    }

    public void deleteNote(String category, int number) {
        List<String> notes = readAll(category);
        if (number < 1 || number > notes.size()) {
            System.out.println("❌ Invalid note number.");
            return;
        }
        notes.remove(number - 1);
        writeAll(category, notes);
        System.out.println("🗑️ Note deleted.");
    }

    public void editNote(String category, int number, String newText) {
        List<String> notes = readAll(category);
        if (number < 1 || number > notes.size()) {
            System.out.println("❌ Invalid note number.");
            return;
        }
        String old = notes.get(number - 1);
        int idx = old.indexOf("] ");
        String time = idx == -1 ? "" : old.substring(0, idx + 2);
        notes.set(number - 1, time + newText);
        writeAll(category, notes);
        System.out.println("✏️ Note edited.");
    }

    private List<String> readAll(String category) {
        List<String> notes = new ArrayList<>();
        File file = new File(getFile(category));
        if (!file.exists()) return notes;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) notes.add(line);
        } catch (IOException ignored) {}
        return notes;
    }

    private void writeAll(String category, List<String> notes) {
        try (FileWriter fw = new FileWriter(getFile(category))) {
            for (String note : notes) fw.write(note + "\n");
        } catch (IOException e) {
            System.out.println("❌ Error writing notes.");
        }
    }
}
