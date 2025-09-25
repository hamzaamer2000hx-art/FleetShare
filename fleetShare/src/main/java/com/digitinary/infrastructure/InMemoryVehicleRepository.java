package com.digitinary.infrastructure;

import com.digitinary.domain.vehicle.Vehicle;

import java.util.*;

/**
 * in memory repository for sorting and retrieving vehicle object
 */
public class InMemoryVehicleRepository {
    //  map to store vehicles (key = vehicle id , value = vehicle object)
    private final Map<String, Vehicle> vehicles = new HashMap<>();

    /**
     * save a vehicle into the repository
     * @param vehicle the {@link Vehicle} object to save
     */
    public void save(Vehicle vehicle) {
        vehicles.put(vehicle.getId(), vehicle);
    }

    /**
     * find a vehicle by it's unique id
     * @param id the unique id for the vehicle
     * @return {@link Optional} containing the Vehicle if found,
     *   or an empty Optional if no vehicle exists with that ID
     */
    public Optional<Vehicle> findById(String id) {
        return Optional.ofNullable(vehicles.get(id));
    }

    /**
     * get all the vehicles stored in the repository
     * @return a (@link Collection) containing all the vehicle object
     */
    public Collection<Vehicle> findAll() {
        return vehicles.values();
    }


}
