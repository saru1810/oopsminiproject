package model;


public class Faculty {
    private int id;
    private String name;
    private String department;
    private String contact;
    private String specialization;

    public Faculty(int id, String name, String department, String contact, String specialization) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.contact = contact;
        this.specialization = specialization;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getContact() { return contact; }
    public String getSpecialization() { return specialization; }
}
