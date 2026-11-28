package model;

public abstract class Employee extends Person {
    protected double salary;
    private String designation;

    public Employee(String name, int id, String contact, double salary, String designation) {
        super(name, id, contact);
        this.salary = salary;
        this.designation = designation;
    }

    public double getSalary() { return salary; }
    public String getDesignation() { return designation; }

    public abstract double calculatePay();
}
