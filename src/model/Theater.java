package model;

public class Theater {
    private int hallNumber;
    private int capacity;

    public Theater(int hallNumber, int capacity) {
        this.hallNumber = hallNumber;
        this.capacity = capacity;
    }

    public int getHallNumber() { return hallNumber; }
    public int getCapacity() { return capacity; }
}
