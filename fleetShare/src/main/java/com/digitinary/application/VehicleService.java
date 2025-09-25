package com.digitinary.application;

import com.digitinary.domain.vehicle.*;
import com.digitinary.infrastructure.InMemoryVehicleRepository;

import java.util.Collection;

public class VehicleService {
    private final InMemoryVehicleRepository repo;

    public VehicleService(InMemoryVehicleRepository repo) {
        this.repo = repo;
    }

    public Vehicle createVehicle(String type, String id, String model, Object... extras) {
        Vehicle vehicle = VehicleFactory.createVehicle(type, id, model, extras);
        repo.save(vehicle);   //  persist it
        return vehicle;
    }

    public Collection<Vehicle> listVehicles() {
        return repo.findAll();
    }
}

