package contacts;

import java.util.Scanner;

public abstract class ContactService<T extends Record> {

    Scanner scanner;
    Contacts contacts;

    public ContactService(Scanner scanner, Contacts contacts) {
        this.scanner = scanner;
        this.contacts = contacts;
    }

    abstract String askName();

    public String askPhoneNumber() {
        System.out.print("Enter the number: > ");
        String number = scanner.nextLine();
        if (contacts.checkNumber(number)) {
            return number;
        } else {
            System.out.println("Wrong number format!");
            return "[no number]";
        }
    }

    abstract void addRecord();

    public void removeRecord() {


        contacts.printContacts();
        System.out.print("Select a record: >");
        int numberToRemove = Integer.parseInt(scanner.nextLine());
        try {
            contacts.getContacts().remove(numberToRemove - 1);
            System.out.println("The record removed!");
        } catch (Exception e) {
            System.out.println("There was an error removing the record!");
        }
    };

    //<T extends Record> void editRecord(T record);
    abstract void editRecord(T record);



}
