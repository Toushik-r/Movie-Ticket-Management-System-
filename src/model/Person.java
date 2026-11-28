package model;

public abstract class Person {
    private String name;
    private int id;
    private String contact;

    public Person(String name, int id, String contact) {
        this.name = name;
        this.id = id;
        this.contact = contact;
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + ": " + name + " (ID " + id + ", " + contact + ")";
    }
}
