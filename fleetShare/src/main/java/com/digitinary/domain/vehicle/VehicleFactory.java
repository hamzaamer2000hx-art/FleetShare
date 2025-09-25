package com.digitinary.domain.vehicle;

import com.digitinary.exception.InvalidVehicleTypeException;

/**
 * Factory class for creating {@link Vehicle} objects.
 */
public class VehicleFactory {
    /**
     * Create a new {@link Vehicle} based on the given type.
     *
     * @param type   the type of vehicle ("car", "ebike", "scooter")
     * @param id     the unique identifier of the vehicle
     * @param model  the model or name of the vehicle
     * @param extras additional parameters specific to the vehicle type
     * @return a new {@link Vehicle} instance
     * @throws InvalidVehicleTypeException if the type is not recognized
     */

    public static Vehicle createVehicle(String type, String id, String model, Object... extras) {
        return switch (type.toLowerCase()) {
            case "car" -> {
                int seats = (int) extras[0];
                String fuelType = (String) extras[1];
                yield new Car(id, model, seats, fuelType);
            }
            case "ebike" -> {
                int batteryCapacity = (int) extras[0];
                yield new EBike(id, model, batteryCapacity);
            }
            case "scooter" -> {
                int range = (int) extras[0];
                yield new Scooter(id, model, range);
            }
            default -> throw new InvalidVehicleTypeException("Unknown vehicle type: " + type);
        };
    }
}


