package com.digitinary.domain.vehicle;

import com.digitinary.domain.common.Money;
/**
 * Abstract base class representing a vehicle in the fleet.
 * A vehicle has an ID, a model, and a state (e.g., available or in use).
 */

public abstract class Vehicle {
    private final String id;
    private final String model;
    private VehicleState state;

    /**
     * Creates a new vehicle with the given ID and model.
     * Initially, the vehicle state is set to AVAILABLE.
     *
     * @param id  unique identifier for the vehicle
     * @param model model name of the vehicle
     */
    protected Vehicle(String id, String model) {
        this.id = id;
        this.model = model;
        this.state = VehicleState.AVAILABLE;
    }

    // Getters
    public String getId() {
        return id;
    }
    public String getModel() {
        return model;
    }
    public VehicleState getState() {
        return state;
    }
    public void markInUse() {
        this.state = VehicleState.IN_USE;
    }
    public void markAvailable() {
        this.state = VehicleState.AVAILABLE;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id='" + id + '\'' +
                ", model='" + model + '\'' +
                ", state=" + state +
                '}';
    }
}
