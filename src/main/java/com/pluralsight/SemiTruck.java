package com.pluralsight;

public class SemiTruck extends Vehicle {
    private int numberOfTrailers;

    public void loadCargo() {
        System.out.println("Loading cargo.");
    }

    public void unloadCargo() {
        System.out.println("Unloading cargo");
    }
}
