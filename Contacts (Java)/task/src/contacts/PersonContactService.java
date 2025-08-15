package contacts;


import java.time.LocalDateTime;
import java.util.Scanner;

public class PersonContactService extends ContactService<PersonRecord> {

    public PersonContactService(Scanner scanner, Contacts contacts) {
        super(scanner, contacts);
    }

    @Override
    public String askName() {
        System.out.print("Enter the name of the person: > ");
        return scanner.nextLine();
    }

    public String askSurname() {
        System.out.print("Enter the surname of the person: > ");
        return scanner.nextLine();
    }


    public String askBirthdate() {
        System.out.print("Enter the birthdate of the person: > ");
        String birthdate = scanner.nextLine();

        if (contacts.checkBirthdate(birthdate)) {
            return birthdate;
        } else {
            System.out.println("Bad birth date!");
            return "[no data]";
        }
    }

    public Gender askGender() {
        System.out.print("Enter the gender (M, F): > ");
        String gender = scanner.nextLine().toUpperCase();
        return switch (gender) {
            case "M" -> Gender.MALE;
            case "F" -> Gender.FEMALE;
            default -> {
                System.out.println("Bad gender!");
                yield Gender.NOT_SPECIFIED;
            }
        };
    }


    @Override
    public void addRecord() {
        String newName = askName();
        String newSurname = askSurname();
        String newBirthdate = askBirthdate();
        Gender newGender = askGender();
        String newNumber = this.askPhoneNumber();

        contacts.addContact(new PersonRecord(newNumber, newName, newSurname, newBirthdate, newGender));
        System.out.println("A record created!");
    }

    @Override
    public void editRecord(PersonRecord record) {

        System.out.println("Select a field (name, surname, birth, gender, number): > ");
        String fieldToEdit = scanner.nextLine();

        switch (fieldToEdit) {
            case "name" -> {
                String name = askName();
                record.setName(name);
                record.setLastModificationTime(LocalDateTime.now());
                System.out.println("The record updated!");
            }
            case "surname" -> {
                String surname = askSurname();
                record.setSurname(surname);
                record.setLastModificationTime(LocalDateTime.now());
                System.out.println("The record updated!");
            }
            case "number" -> {
                String phoneNumber = this.askPhoneNumber();
                record.setPhoneNumber(phoneNumber);
                record.setLastModificationTime(LocalDateTime.now());
                System.out.println("The record updated!");
            }
            case "birthdate" -> {
                String birthdate = askBirthdate();
                record.setBirthdate(birthdate);
                record.setLastModificationTime(LocalDateTime.now());
                System.out.println("The record updated!");
            }
            case "gender" -> {
                Gender gender = askGender();
                record.setGender(gender);
                record.setLastModificationTime(LocalDateTime.now());
                System.out.println("The record updated!");
            }
            default -> System.out.println("Wrong command!");
        }
    }


}
