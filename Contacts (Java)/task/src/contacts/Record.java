package contacts;

import java.io.Serializable;
import java.time.LocalDateTime;

public abstract class Record implements Serializable {

    String phoneNumber;
    LocalDateTime creationTime;
    LocalDateTime lastModificationTime;

    public Record(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        this.creationTime = LocalDateTime.now();
        this.lastModificationTime = LocalDateTime.now();
    }

    public abstract String appendedValues();

    public abstract void printAllInfo();

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    public void setLastModificationTime(LocalDateTime lastModificationTime) {
        this.lastModificationTime = lastModificationTime;
    }

    public LocalDateTime getLastModificationTime() {
        return lastModificationTime;
    }
}
