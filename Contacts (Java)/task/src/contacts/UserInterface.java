package contacts;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface implements Serializable {
    private static final long serialVersionUID = 1L;
    private static Scanner scanner;
    private Contacts contacts;
    private PersonContactService personService;
    private OrganizationContactService orgService;
    private String filepath;
    private State UIState;

    boolean toShutdown;
    Record activeRecord;
    List<contacts.Record> currentRecords;




    public UserInterface(Scanner scanner, Contacts contacts, PersonContactService personContactService, OrganizationContactService organizationContactService, String filepath) {
        this.scanner = scanner;
        this.contacts = contacts;
        this.personService = personContactService;
        this.orgService = organizationContactService;
        this.filepath = filepath;
        this.UIState = State.MENU;

        toShutdown = false;
        activeRecord = null;
        currentRecords = this.contacts.getContacts();
    }

    public enum State {
        MENU,
        SEARCH,
        RECORD,
        LIST
    }


    public void start() throws IOException {

        while (true) {

            if (toShutdown) break;

            switch (UIState) {
                case MENU -> {
                    currentRecords = contacts.getContacts();
                    toShutdown = performMenu();
                }
                case RECORD -> {
                    performRecord(activeRecord);
                }
                case LIST -> {
                    activeRecord = performList();
                }
                case SEARCH -> {
                    activeRecord = performSearch(currentRecords);
                }
            }


        }


    }

    private Record performSearch(List<contacts.Record> records) {
        System.out.println();
        System.out.print("[search] Enter action ([number], back, again): ");
        System.out.print("> ");

        String action = scanner.nextLine();
        if (action.equalsIgnoreCase("back")) {
            this.UIState = State.MENU;
            return null;
        }

        if (action.equalsIgnoreCase("again")) {
            currentRecords = searchOption();
            return null;
        }

        try {
            int number = Integer.parseInt(action);
            this.UIState = State.RECORD;
            return records.get(number - 1);
        } catch (NumberFormatException e) {
            System.out.println("Unknown command!");
        } catch (IndexOutOfBoundsException e)

        {
            System.out.println("Invalid number!");
        }

        return null;


    }

    private Record performList() {
        System.out.println();
        System.out.print("[list] Enter action ([number], back): ");
        System.out.print("> ");

        String action = scanner.nextLine();
        if (action.equalsIgnoreCase("back")) {
            this.UIState = State.MENU;
            return null;
        }

        try {
            int number = Integer.parseInt(action);
            this.UIState = State.RECORD;
            return contacts.getContacts().get(number - 1);
        } catch (NumberFormatException e) {
        System.out.println("Unknown command!");
    } catch (IndexOutOfBoundsException e)

    {
        System.out.println("Invalid number!");
    }

        return null;
}

private void performRecord(Record r) {
    System.out.println();
        r.printAllInfo();
    System.out.println();
    System.out.println("[record] Enter action (edit, delete, menu): ");
    System.out.print("> ");
    String action = scanner.nextLine();

    switch (action) {
        case "edit" -> {
            editRecordOption(r);
            saveData();
        }
        case "delete" -> {
            removeRecordOption(r);
            saveData();
            this.UIState = State.MENU;
        }
        case "menu" -> {
            this.UIState = State.MENU;
        }
        default -> {
            System.out.println("Unknown command!");
        }
    }
}

private boolean performMenu() {
    System.out.println();
    System.out.print("[menu] Enter action (add, list, search, count, exit): > ");
    String action = scanner.nextLine();
    if (action.equals("exit")) {
        return true;
    }

    switch (action) {
        case "add" -> {
            addRecordOption();
            saveData();
        }
        case "count" -> {
            if (contacts.getContacts().size() == 1) {
                System.out.println("The phone has 1 record");
            } else {
                System.out.printf("The phone book has %d records.", contacts.getContacts().size());
                System.out.println();
            }
        }
        case "list" -> {

            if (contacts.getContacts().isEmpty()) {
                System.out.println("No records found!");
            } else {
                contacts.printContacts();

                this.UIState = State.LIST;
            }
        }
        case "search" -> {
            currentRecords = searchOption();
            if (currentRecords.isEmpty()) {
                currentRecords = contacts.getContacts();
                this.UIState = State.MENU;
            } else {
                this.UIState = State.SEARCH;
            }
        }
        case "exit" -> {
            return true;
        }
        default -> System.out.println("Unknown command!");
    }
    return false;
}

public List<contacts.Record> searchOption() {
    System.out.println();
    System.out.println("Enter search query: ");
    System.out.print("> ");
    String search = scanner.nextLine().trim();

    List<contacts.Record> results = new ArrayList<>();
    for (contacts.Record r : this.contacts.getContacts()) {
        if (r.appendedValues().toLowerCase().contains(search.trim().toLowerCase())) {
            results.add(r);
        }
    }

    if (results.isEmpty()) {
        System.out.println("No records found!");
        return results;
    }

    System.out.println("Found " + results.size() + " results:");
    for (int i = 0; i < results.size(); i++) {
        System.out.println(i + 1 + ". " + results.get(i));
    }
    return results;
}

public void addRecordOption() {
    System.out.println();
    System.out.println("Enter the type (person, organization):");
    System.out.print("> ");
    String option = scanner.nextLine();

    if (option.equalsIgnoreCase("person")) {
        personService.addRecord();
    } else if (option.equalsIgnoreCase("organization")) {
        orgService.addRecord();
    } else {
        System.out.println("Unknown option!");
    }
}


public void removeRecordOption(Record r) {

    this.contacts.getContacts().remove(r);
    System.out.println("Record removed");
}


private void editRecordOption(Record r) {


    if (r instanceof PersonRecord) {
        personService.editRecord((PersonRecord) r);
    } else {
        orgService.editRecord((OrganizationRecord) r);
    }
}


private void performSave() {
    if (filepath != null && !filepath.isEmpty()) {
        try {
            contacts.saveToFile(filepath);
        } catch (IOException e) {
            System.err.println("Error saving to file '" + filepath + "': " + e.getMessage());
        }
    }
}

private void saveData() {
    if (filepath == null || filepath.isEmpty()) {

        System.out.print("Specify the file path to save the phone book: > ");
        String userProvidedPath = scanner.nextLine().trim();


        if (userProvidedPath == null || userProvidedPath.isEmpty()) {
            System.out.println("Invalid file path provided. Data not saved to file.");
            return;
        }


        this.filepath = userProvidedPath;
    }

    performSave();
}



}
