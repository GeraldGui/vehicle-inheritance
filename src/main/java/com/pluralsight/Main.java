package com.pluralsight;

public class  Main {
    public static void main(String[] args) {
        Moped slowRide = new Moped();

        slowRide.setColor("Red");
        System.out.println(slowRide.getColor());

        slowRide.setFuelCapacity(5);
        System.out.println(slowRide.getFuelCapacity());


    }
}
