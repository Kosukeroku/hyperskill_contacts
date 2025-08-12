package contacts;

import java.util.Scanner;

public class UserInterface {
    private static Scanner scanner = new Scanner(System.in);

    public UserInterface() {
    }

    public static void start() {
        String newName = askName();
        String newSurname = askSurname();
        String newNumber = askNumber();
        addRecord(newName, newSurname, newNumber);
        checkFirstStage();


    }

    public static String askName() {
        System.out.println("Enter the name of the person:");
        System.out.print("> ");
        return scanner.nextLine();
    }

    public static String askSurname() {
        System.out.println("Enter the surname of the person:");
        System.out.print("> ");
        return scanner.nextLine();
    }

    public static String askNumber() {
        System.out.println("Enter the number:");
        System.out.print("> ");
        return scanner.nextLine();
    }

    public static void addRecord(String name, String surname, String number) {
        Contacts.addContact(new Record(name, surname, number));
        System.out.println("A record created!");
    }

    public static void checkFirstStage() {
        if (Contacts.getContacts().size() == 1) {
            System.out.println("A phone book with a single record created!");
        }
    }

}
