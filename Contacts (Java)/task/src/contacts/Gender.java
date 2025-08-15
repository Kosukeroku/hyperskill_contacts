package contacts;

import java.io.Serializable;

public enum Gender implements Serializable {
    MALE("M"), FEMALE("F"), NOT_SPECIFIED("[no data]");

    private String abb;

    Gender(String abb) {
        this.abb = abb;
    }

    @Override
    public String toString() {
        return this.abb;
    }

}
