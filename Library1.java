import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// 1. Model class to hold library access details for each person
 public class LibraryRecord {
    private String name;
    private String dept;
    private String bookName;
    private String dateReceived; // Date user received/issued the book
    private String lastDate;     // Due date to return the book

    // Constructor
    public LibraryRecord(String name, String dept, String bookName, String dateReceived, String lastDate) {
        this.name = name;
        this.dept = dept;
        this.bookName = bookName;
        this.dateReceived = dateReceived;
        this.lastDate = lastDate;
    }

    // Getter
    public String getName() { return name; }

    // Display formatted record details
    public void displayRecord() {
        System.out.println("-----------------------------------");
        System.out.println("Name          : " + name);
        System.out.println("Department    : " + dept);
        System.out.println("Book Name     : " + bookName);
        System.out.println("Date Received : " + dateReceived);
        System.out.println("Last Date     : " + lastDate);
        System.out.println("-----------------------------------");
    }
}

// 2. Class to manage and store records for multiple people
class LibrarySystem {
    private List<LibraryRecord> records;

    public LibrarySystem() {
        this.records = new ArrayList<>();
    }

    // Add new entry to system
    public void addRecord(LibraryRecord record) {
        records.add(record);
        System.out.println("\n✅ Record saved successfully for " + record.getName() + "!");
    }

    // View all records
    public void displayAllRecords() {
        System.out.println("\n===================================");
        System.out.println("     ALL LIBRARY ACCESS RECORDS    ");
        System.out.println("===================================");
        if (records.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (LibraryRecord record : records) {
            record.displayRecord();
        }
    }

    // Search records by Name
    public void searchByName(String searchName) {
        boolean found = false;
        System.out.println("\n--- Search Results for: " + searchName + " ---");
        for (LibraryRecord record : records) {
            if (record.getName().equalsIgnoreCase(searchName)) {
                record.displayRecord();
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ No records found matching name: " + searchName);
        }
    }
}

// 3. Interactive Execution Entry Point
public class Main {
    public static void main(String[] args) {
        // Scanner works as Java's scanf function for reading terminal input
        Scanner scanner = new Scanner(System.in);
        LibrarySystem library = new LibrarySystem();
        boolean running = true;

        System.out.println("===================================");
        System.out.println("    LIBRARY ACCESS SYSTEM          ");
        System.out.println("===================================");

        // Infinite menu loop allows receiving inputs for multiple users anytime
        while (running) {
            System.out.println("\nSelect an action:");
            System.out.println("1. Add New Library Entry");
            System.out.println("2. Display All Entries");
            System.out.println("3. Search Entry by Person Name");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n--- Enter Details ---");

                    System.out.print("Enter Name          : ");
                    String name = scanner.nextLine().trim();

                    System.out.print("Enter Department    : ");
                    String dept = scanner.nextLine().trim();

                    System.out.print("Enter Book Name     : ");
                    String bookName = scanner.nextLine().trim();

                    System.out.print("Enter Date Received : ");
                    String dateReceived = scanner.nextLine().trim();

                    System.out.print("Enter Last Date     : ");
                    String lastDate = scanner.nextLine().trim();

                    // Store new record
                    LibraryRecord record = new LibraryRecord(name, dept, bookName, dateReceived, lastDate);
                    library.addRecord(record);
                    break;

                case "2":
                    library.displayAllRecords();
                    break;

                case "3":
                    System.out.print("\nEnter Name to search: ");
                    String searchName = scanner.nextLine().trim();
                    library.searchByName(searchName);
                    break;

                case "4":
                    System.out.println("\nExiting System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please enter 1, 2, 3, or 4.");
            }
        }

        scanner.close();
    }
}