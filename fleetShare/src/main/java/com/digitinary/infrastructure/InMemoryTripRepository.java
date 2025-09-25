package com.digitinary.infrastructure;

import com.digitinary.domain.trip.Trip;

import java.util.*;

/**\
 * in memory repository for sorting and retrieving trip objects
 */
public class InMemoryTripRepository {
    //stores trip in a map (key=tripId , value = Trip object)
    private final Map<String, Trip> trips = new HashMap<>();

    /**
     * save a trip into the repository
     * @param trip the {@link Trip} object to save.
     */
    public void save(Trip trip) {
        trips.put(trip.getId(), trip);
    }

    /**
     * find a trip by it is unique id
     * @param id the unique id for the trip
     * @return an {@link Optional} containing the trip if found,
     * or empty optional if no trip exist with that id
     */
    public Optional<Trip> findById(String id) {
        return Optional.ofNullable(trips.get(id));
    }

    /**
     * get all trips currently stored in the repository
     * @return a {@link Collection} containing all trip objects
     */
    public Collection<Trip> findAll() {
        return trips.values();
    }

}
