package com.digitinary.domain.trip;

import com.digitinary.domain.common.Distance;
import com.digitinary.domain.common.Money;
import com.digitinary.domain.user.MembershipTier;
import com.digitinary.domain.vehicle.VehicleState;
import com.digitinary.domain.vehicle.Vehicle;
import com.digitinary.domain.pricing.PricingStrategy;
import com.digitinary.domain.user.User;
import com.digitinary.exception.InvalidTripStateException;

import java.time.Duration;
import java.time.Instant;

public class Trip {
    private final String id;
    private final String userId;
    private final String vehicleId;
    private Instant start;
    private Instant end;
    private TripState state;
    private Money price;

    public Trip(String id, String userId, String vehicleId) {
        this.id = id;
        this.userId = userId;
        this.vehicleId = vehicleId;
        this.state = TripState.CREATED;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getVehicleId() { return vehicleId; }
    public TripState getState() { return state; }
    public Money getPrice() { return price; }

    // allow TripService to set price
    public void setPrice(Money price) {
        this.price = price;
    }

    public Duration getDuration() {
        if (start == null || end == null) {
            throw new IllegalStateException("Trip is not finished yet");
        }
        return Duration.between(start, end);
    }

    public void start() {
        if (state != TripState.CREATED) {
            throw new InvalidTripStateException("Trip already started or finished");
        }
        this.start = Instant.now();
        this.state = TripState.IN_PROGRESS;
    }

    public void stop() {
        if (state != TripState.IN_PROGRESS) {
            throw new InvalidTripStateException("Trip is not in progress");
        }
        this.end = Instant.now();
        this.state = TripState.COMPLETED;
    }

    @Override
    public String toString() {
        return "Trip[" + id + " user=" + userId + " vehicle=" + vehicleId + " state=" + state + "]";
    }
}


