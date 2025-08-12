package contacts;

import java.util.ArrayList;
import java.util.List;

public class Contacts {
    private static List<Record> contacts = new ArrayList<>();

    public Contacts() {
    }

    public static void addContact(Record record) {
        contacts.add(record);
    }

    public static List<Record> getContacts() {
        return contacts;
    }
}
