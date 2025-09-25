package com.digitinary.domain.vehicle;

import com.digitinary.domain.common.Money;

public class EBike extends Vehicle{
    private int batteryCapacity; // in Wh

    public EBike(String id, String model, int batteryCapacity) {
        super(id, model);
        this.batteryCapacity = batteryCapacity;
    }

    public int getBatteryCapacity() { return batteryCapacity; }

    @Override
    public String toString() {
        return "EBike{" +
                "batteryCapacity=" + batteryCapacity +
                '}';
    }
}
