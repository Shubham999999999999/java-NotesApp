import java.io.*;
import java.util.Scanner;

public class NotesApp {

    private static final String FILE_NAME = "notes.txt";

    // Write notes to file
    public static void writeNote(String note, boolean append) {
        try (FileWriter fw = new FileWriter(FILE_NAME, append);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(note);
            bw.newLine();
            System.out.println("✅ Note saved successfully!");
        } catch (IOException e) {
            System.out.println("⚠ Error while writing note: " + e.getMessage());
        }
    }

    // Read notes from file
    public static void readNotes() {
        try (FileReader fr = new FileReader(FILE_NAME);
             BufferedReader br = new BufferedReader(fr)) {

            String line;
            System.out.println("\n📒 Your Notes:");
            while ((line = br.readLine()) != null) {
                System.out.println("- " + line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("⚠ No notes found. File not created yet.");
        } catch (IOException e) {
            System.out.println("⚠ Error while reading notes: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== Notes App ======");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter your note: ");
                    String note = sc.nextLine();
                    writeNote(note, true); // append mode
                    break;
                case 2:
                    readNotes();
                    break;
                case 3:
                    System.out.println("👋 Exiting Notes App...");
                    break;
                default:
                    System.out.println("⚠ Invalid choice! Try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}
