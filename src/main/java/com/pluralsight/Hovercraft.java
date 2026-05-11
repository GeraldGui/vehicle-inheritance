package com.pluralsight;

public class Hovercraft extends Vehicle {
    protected int airCushionPressure;

    public void hover() {
        if (airCushionPressure > 200) {
            startEngine();
            accelerate();
        } else {
            System.out.println("Not enough pressure.");
            brake();
            stopEngine();
        }
    }
}
