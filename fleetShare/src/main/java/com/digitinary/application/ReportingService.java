package com.digitinary.application;

import com.digitinary.domain.common.Money;
import com.digitinary.infrastructure.InMemoryTripRepository;
import com.digitinary.infrastructure.InMemoryVehicleRepository;

import java.util.Map;
import java.util.stream.Collectors;

public class ReportingService {
    private final InMemoryTripRepository tripRepo;

    public ReportingService(InMemoryTripRepository tripRepo) { this.tripRepo = tripRepo; }

    public void report() {
        double revenue = tripRepo.findAll().stream()
                .filter(t -> t.getPrice() != null)
                .mapToDouble(t -> Double.parseDouble(t.getPrice().toString().split(" ")[0]))
                .sum();

        long completed = tripRepo.findAll().stream()
                .filter(t -> t.getPrice() != null)
                .count();

        System.out.println("=== REPORT ===");
        System.out.println("Trips completed: " + completed);
        System.out.println("Total revenue: " + revenue + " USD");
    }
}
