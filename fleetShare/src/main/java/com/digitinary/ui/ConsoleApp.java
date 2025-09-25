package com.digitinary.ui;

import com.digitinary.application.ReportingService;
import com.digitinary.application.TripService;
import com.digitinary.application.VehicleService;
import com.digitinary.domain.common.Distance;
import com.digitinary.domain.pricing.HybridPricing;
import com.digitinary.domain.user.MembershipTier;
import com.digitinary.infrastructure.InMemoryTripRepository;
import com.digitinary.infrastructure.InMemoryUserRepository;
import com.digitinary.infrastructure.InMemoryVehicleRepository;
import com.digitinary.domain.user.User;


import java.util.Scanner;

public class ConsoleApp {
    public static void main(String[] args) {


        InMemoryUserRepository userRepo = new InMemoryUserRepository();
        InMemoryVehicleRepository vehicleRepo = new InMemoryVehicleRepository();
        InMemoryTripRepository tripRepo = new InMemoryTripRepository();

        VehicleService vehicleService = new VehicleService(vehicleRepo);
        TripService tripService = new TripService(userRepo, vehicleRepo, tripRepo);
        ReportingService reporting = new ReportingService(tripRepo);

        Scanner sc = new Scanner(System.in);

        // preload vehicles
        vehicleService.createVehicle("car", "v1", "Toyota" , 5 , "diesel");
        vehicleService.createVehicle("ebike", "v2", "Xiaomi EBike" , 300);
        vehicleService.createVehicle("scooter" , "v3" , "BYD scooter" , 100);

        while (true) {
            System.out.println("\n=== FleetShare Menu ===");
            System.out.println("1. Register User");
            System.out.println("2. List Vehicles");
            System.out.println("3. Start Trip");
            System.out.println("4. Stop Trip");
            System.out.println("5. Reports");
            System.out.println("0. Exit");
            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Enter user id: ");
                        String id = sc.nextLine();
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        User user = new User(id, name, MembershipTier.STANDARD);
                        userRepo.save(user);
                        System.out.println("User registered.");
                    }
                    case "2" -> vehicleService.listVehicles().forEach(System.out::println);
                    case "3" -> {
                        System.out.print("User id: ");
                        String u = sc.nextLine();
                        System.out.print("Vehicle id: ");
                        String v = sc.nextLine();
                        String tripId = u + "-" + v;
                        tripService.startTrip(tripId, u, v);
                        System.out.println("Trip started with ID: " + tripId);
                    }
                    case "4" -> {
                        System.out.print("Trip id (userId-vehicleId): ");
                        String tripId = sc.nextLine();
                        System.out.print("Distance in km: ");
                        double d = Double.parseDouble(sc.nextLine());

                        // choose strategy here
                        tripService.setPricingStrategy(new HybridPricing());

                        var trip = tripService.stopTrip(tripId, new Distance(d));

                        // ✅ show userId + vehicleId automatically
                        System.out.println("Trip stopped. UserId=" + trip.getUserId()
                                + " VehicleId=" + trip.getVehicleId()
                                + " Price=" + trip.getPrice());
                    }
                    case "5" -> reporting.report();
                    case "0" -> System.exit(0);
                }
            } catch (RuntimeException e) {
                System.out.println(" Error: " + e.getMessage());
            }
        }
    }
}
