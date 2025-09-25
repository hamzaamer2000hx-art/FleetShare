package com.digitinary.domain.vehicle;

import com.digitinary.domain.common.Money;

public class Scooter extends Vehicle{

    private int weightLimit; // in kg

    public Scooter(String id, String model, int weightLimit) {
        super(id, model);
        this.weightLimit = weightLimit;
    }

    public int getWeightLimit() { return weightLimit; }

    @Override
    public String toString() {
        return "Scooter{" +
                "weightLimit=" + weightLimit +
                '}';
    }
}


