package FileInputeOuputeNotesApp;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        NotesManager nm = new NotesManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n📝 Notes App Menu:");
            System.out.println("1 - Add Note");
            System.out.println("2 - View Notes");
            System.out.println("3 - Search Notes");
            System.out.println("4 - Count Notes");
            System.out.println("5 - Clear Notes");
            System.out.println("6 - Delete Note");
            System.out.println("7 - Edit Note");
            System.out.println("8 - List Categories");
            System.out.println("9 - Show All Notes");
            System.out.println("0 - Exit");
            System.out.print("Choose an option: ");
            String op = sc.nextLine();

            if (op.equals("0")) {
                System.out.println("👋 Bye!");
                break;
            }

            if (op.equals("8")) {
                nm.listCategories();
                continue;
            }

            if (op.equals("9")) {
                nm.showAllNotes();
                continue;
            }

            System.out.print("📁 Enter category name: ");
            String cat = sc.nextLine();

            switch (op) {
                case "1":
                    System.out.print("📝 Enter note: ");
                    nm.addNote(cat, sc.nextLine());
                    break;
                case "2":
                    nm.listNotes(cat);
                    break;
                case "3":
                    System.out.print("🔍 Keyword to search: ");
                    nm.searchNotes(cat, sc.nextLine());
                    break;
                case "4":
                    nm.countNotes(cat);
                    break;
                case "5":
                    nm.clearNotes(cat);
                    break;
                case "6":
                    System.out.print("Note number to delete: ");
                    nm.deleteNote(cat, Integer.parseInt(sc.nextLine()));
                    break;
                case "7":
                    System.out.print("Note number to edit: ");
                    int num = Integer.parseInt(sc.nextLine());
                    System.out.print("New note text: ");
                    nm.editNote(cat, num, sc.nextLine());
                    break;
                default:
                    System.out.println("❌ Invalid input.");
            }
        }

        sc.close();
    }
}
