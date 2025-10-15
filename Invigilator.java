package invigilation;

import java.io.Serializable;

public class Invigilator implements Serializable {
    private int id;
    private String name;
    private String department;
    private String contact;

    public Invigilator(int id, String name, String department, String contact) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.contact = contact;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getContact() { return contact; }

    @Override
    public String toString() {
        return String.format("[%d] %s | Dept: %s | Contact: %s", id, name, department, contact);
    }
}