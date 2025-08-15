package contacts;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

        String filepath = null;
        Contacts contacts = null;

        if (args.length > 0) {
            filepath = args[0];
            File file = new File(filepath);
            if (file.exists() && file.isFile()) {
                System.out.println("Loading data from file: " + filepath);
                contacts = Contacts.loadFromFile(filepath);
                System.out.println("Loaded records: " + contacts.getContacts().size());
            } else {
                System.out.println("File not found. Creating a new phone book at: " + filepath);
                contacts = new Contacts();
            }
        } else {
            System.out.println("No file specified. Starting a new contact book.");
            contacts = new Contacts();
        }

        Scanner scanner = new Scanner(System.in);
        PersonContactService personService = new PersonContactService(scanner, contacts);
        OrganizationContactService orgService = new OrganizationContactService(scanner, contacts);

        UserInterface ui = new UserInterface(scanner, contacts, personService, orgService, filepath);

        ui.start();
    }
}
