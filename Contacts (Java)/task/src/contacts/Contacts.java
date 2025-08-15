package contacts;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Contacts implements Serializable {
    private List<Record> contacts;
    private static final long serialVersionUID = 1L;;


    public Contacts() {
        this.contacts = new ArrayList<>();
    }

    public static Contacts loadFromFile(String filepath) {
        try (FileInputStream fis = new FileInputStream(filepath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {


                List<Record> loadedContacts = (List<Record>) ois.readObject();

                Contacts contactsInstance = new Contacts();
                contactsInstance.contacts = loadedContacts;
                return contactsInstance;

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading contacts from file '" + filepath + "': " + e.getMessage());
        } catch (ClassCastException e) {
            System.err.println("Error: Loaded data format is incompatible (ClassCastException).");
        }

        System.out.println("Starting with an empty phone book.");
        return new Contacts();
    }

    public void saveToFile(String filepath) throws IOException {
        // Use try-with-resources to ensure streams are closed properly
        try (FileOutputStream fos = new FileOutputStream(filepath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(this.contacts);

        }
    }

    public void addContact(Record record) {
        contacts.add(record);
    }

    public boolean checkNumber(String number){
        String pattern =
                "\\+?\\([a-zA-Z0-9]{1,}\\)(?:[ -][a-zA-Z0-9]{2,})*" +  // Case 1: First group in parentheses
                        "|" +
                        "\\+?[a-zA-Z0-9]{1,}[ -]\\([a-zA-Z0-9]{2,}\\)(?:[ -][a-zA-Z0-9]{2,})*" +  // Case 2: Second group in parentheses
                        "|" +
                        "\\+?[a-zA-Z0-9]{1,}(?:[ -][a-zA-Z0-9]{2,})*";  // Case 3: No parentheses

        if (number != null && number.matches(pattern)) {
            return true;
        }
        return false;
    }

    public  boolean checkBirthdate(String birthdate){
        String pattern = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$";
        if (birthdate != null && birthdate.matches(pattern)) {
            return true;
        }
        return false;
    }

    public List<Record> getContacts() {
        return contacts;
    }

    public void printContacts() {
        for (int i = 1; i <= contacts.size(); i++) {
            System.out.printf("%d. %s", i, contacts.get(i - 1));
            System.out.println();
        }
    }


}
