package com.digitinary.application;

import com.digitinary.domain.common.Distance;
import com.digitinary.domain.common.Money;
import com.digitinary.domain.vehicle.Vehicle;
import com.digitinary.domain.vehicle.VehicleState;
import com.digitinary.exception.InvalidTripStateException;
import com.digitinary.exception.UserNotFoundException;
import com.digitinary.exception.VehicleNotAvailableException;
import com.digitinary.exception.VehicleNotFoundException;
import com.digitinary.infrastructure.InMemoryTripRepository;
import com.digitinary.infrastructure.InMemoryUserRepository;
import com.digitinary.infrastructure.InMemoryVehicleRepository;
import com.digitinary.domain.pricing.PricingStrategy;
import com.digitinary.domain.trip.Trip;
import com.digitinary.domain.user.User;

import java.util.Optional;

public class TripService {
    private final InMemoryUserRepository userRepo;
    private final InMemoryVehicleRepository vehicleRepo;
    private final InMemoryTripRepository tripRepo;
    private PricingStrategy pricingStrategy; // strategy chosen at runtime

    public TripService(InMemoryUserRepository userRepo,
                       InMemoryVehicleRepository vehicleRepo,
                       InMemoryTripRepository tripRepo) {
        this.userRepo = userRepo;
        this.vehicleRepo = vehicleRepo;
        this.tripRepo = tripRepo;
    }

    //  configure which pricing strategy to use
    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    //  start a new trip
    public Trip startTrip(String tripId, String userId, String vehicleId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User " + userId + " not found"));

        Vehicle vehicle = vehicleRepo.findById(vehicleId)
                .orElseThrow(() -> new VehicleNotFoundException("Vehicle " + vehicleId + " not found"));

        if (vehicle.getState() != VehicleState.AVAILABLE) {
            throw new VehicleNotAvailableException("Vehicle " + vehicleId + " is not available");
        }

        Trip trip = new Trip(tripId, userId, vehicleId);
        trip.start();
        vehicle.markInUse();
        tripRepo.save(trip);

        return trip;
    }

    //  stop a trip and calculate price using the current pricing strategy
    public Trip stopTrip(String tripId, Distance distance) {
        Trip trip = tripRepo.findById(tripId)
                .orElseThrow(() -> new InvalidTripStateException("Trip " + tripId + " not found"));

        User user = userRepo.findById(trip.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User " + trip.getUserId() + " not found"));

        Vehicle vehicle = vehicleRepo.findById(trip.getVehicleId())
                .orElseThrow(() -> new VehicleNotFoundException("Vehicle " + trip.getVehicleId() + " not found"));

        if (pricingStrategy == null) {
            throw new IllegalStateException("No pricing strategy set! Call setPricingStrategy() first.");
        }

        //  mark the trip as completed (sets end time + state)
        trip.stop();

        //  now safe to calculate duration and price
        Money price = pricingStrategy.price(trip.getDuration(), distance, user.getTier());
        trip.setPrice(price);

        // debit user account and release vehicle
        user.debit(price);
        vehicle.markAvailable();

        return trip;
    }
}
