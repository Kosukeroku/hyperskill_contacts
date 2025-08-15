package contacts;

import java.time.LocalDateTime;
import java.util.Scanner;

public class OrganizationContactService extends ContactService<OrganizationRecord> {

    public OrganizationContactService(Scanner scanner, Contacts contacts) {
        super(scanner, contacts);
    }

    @Override
    public String askName() {
        System.out.print("Enter the organization name: > ");
        return scanner.nextLine();
    }

    public String askAddress() {
        System.out.print("Enter the address: > ");
        return scanner.nextLine();
    }

    @Override
    public void addRecord() {
        String newName = askName();
        String newAddress = askAddress();
        String newNumber = this.askPhoneNumber();

        contacts.addContact(new OrganizationRecord(newNumber, newName, newAddress));
        System.out.println("A record created!");
    }

    @Override
    public void editRecord(OrganizationRecord record) {

        System.out.print("Select a field (address, number): > ");
        String fieldToEdit = scanner.nextLine();

        switch (fieldToEdit) {
            case "address" -> {
                String address = askAddress();
                record.setAddress(address);
                record.setLastModificationTime(LocalDateTime.now());
                System.out.println("The record updated!");
            }
            case "number" -> {
                String phoneNumber = this.askPhoneNumber();
                record.setPhoneNumber(phoneNumber);
                record.setLastModificationTime(LocalDateTime.now());
                System.out.println("The record updated!");
            }
            default -> System.out.println("Wrong command!");
        }
    }


}
