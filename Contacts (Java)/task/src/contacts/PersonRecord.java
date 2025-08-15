package contacts;

import java.io.Serializable;

public class PersonRecord extends Record implements Serializable {

    private String name;
    private String surname;
    private String birthdate;
    private Gender gender;

    public PersonRecord(String phoneNumber, String name, String surname, String birthdate, Gender gender) {
        super(phoneNumber);
        this.name = name;
        this.surname = surname;
        this.birthdate = birthdate;
        this.gender = gender;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return this.name + " " + this.surname;
    }

    @Override
    public void printAllInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Surname: " + this.surname);
        System.out.println("Birth date: " + this.birthdate);
        System.out.println("Gender: " + this.gender);
        System.out.println("Number: " + super.getPhoneNumber());
        System.out.println("Time created: " + super.getCreationTime());
        System.out.println("Time last edit: " + super.getLastModificationTime());
    }

    @Override
    public String appendedValues() {
        return this.name + " " + this.surname + " " + this.birthdate + " " + this.gender + " " + super.getPhoneNumber();
    }
}
