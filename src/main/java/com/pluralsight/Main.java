package com.pluralsight;

public class  Main {
    public static void main(String[] args) {
        Moped slowRide = new Moped();

        slowRide.setColor("Red");
        System.out.println(slowRide.getColor());

        slowRide.setFuelCapacity(5);
        System.out.println(slowRide.getFuelCapacity());

        slowRide.maxWeight = 400;
        System.out.println("Moped able to ride?");
        slowRide.ride();
        System.out.println("===================================\n");

        Car car = new Car();

        car.openTrunk();

        car.closeTrunk();
        System.out.println("===================================\n");

        SemiTruck semiTruck = new SemiTruck();

        semiTruck.loadCargo();

        semiTruck.unloadCargo();
        System.out.println("===================================\n");

        Hovercraft hovercraft = new Hovercraft();

        hovercraft.airCushionPressure = 250;
        hovercraft.hover();



    }
}
