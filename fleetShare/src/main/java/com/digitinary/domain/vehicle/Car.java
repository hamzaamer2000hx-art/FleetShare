package com.digitinary.domain.vehicle;

public class Car extends Vehicle{
    private int seats;
    private String fuelType;

    public Car(String id, String model, int seats, String fuelType) {
        super(id, model);
        this.seats = seats;
        this.fuelType = fuelType;
    }

    public int getSeats() { return seats; }
    public String getFuelType() { return fuelType; }

    @Override
    public String toString() {
        return "Car{" +
                "seats=" + seats +
                ", fuelType='" + fuelType + '\'' +
                '}';
    }
}


