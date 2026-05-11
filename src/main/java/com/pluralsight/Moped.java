package com.pluralsight;

public class Moped extends Vehicle {
    protected int maxWeight;

    public void ride() {
        if (maxWeight > 300) {
            System.out.println("Moped overweight!");
            stopEngine();
        } else {
            startEngine();
        }
    }
}
