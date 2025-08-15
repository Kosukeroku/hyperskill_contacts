package contacts;

import java.io.Serializable;

public class OrganizationRecord extends Record implements Serializable {
    private String name;
    private String address;

    public OrganizationRecord(String phoneNumber, String name, String address) {
        super(phoneNumber);
        this.name = name;
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public void printAllInfo() {
        System.out.println("Organization name: " + this.name);
        System.out.println("Address: " + this.address);
        System.out.println("Number: " + this.getPhoneNumber());
        System.out.println("Time created: " + super.getCreationTime());
        System.out.println("Time last edit: " + super.getLastModificationTime());
    }

    @Override
    public String appendedValues() {
        return this.name + " " + this.address + " " + super.getPhoneNumber();
    }
}
