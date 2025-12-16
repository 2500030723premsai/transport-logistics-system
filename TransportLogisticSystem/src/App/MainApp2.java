package App;
import Model.*;
import Planner.*;
import Exception.*;

import java.io.*;
import java.util.*;
public class MainApp2 {

    public static void main(String[] args) throws Exception {

        List<Routes> routes = new ArrayList<>();
        List<Vehicle> vehicles = new ArrayList<>();

        // ---------- READ routes.csv ----------
        try (Scanner sc = new Scanner(new File("C:\\Users\\pream\\OneDrive\\Desktop\\routes.csv"))) {

            sc.nextLine(); 

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                routes.add(new Routes(
                        data[0],
                        Double.parseDouble(data[1]),
                        Double.parseDouble(data[2])
                ));
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error reading routes.csv");
        }

        // ---------- PRINT ROUTES ----------
        System.out.println("\n----- ROUTE DETAILS -----");
        for (Routes r : routes) {
            System.out.println(
                    "Route ID: " + r.getRouteId() +
                    ", Distance: " + r.getDistance() +
                    ", Load: " + r.getLoad()
            );
        }

        // ---------- READ fleet.csv ----------
        try (Scanner sc = new Scanner(new File("C:\\Users\\pream\\OneDrive\\Desktop\\fleet.csv"))) {

            sc.nextLine();

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                if (data[1].equalsIgnoreCase("Truck")) {
                    vehicles.add(new Truck(
                            data[0],
                            Double.parseDouble(data[2]),
                            Double.parseDouble(data[3]),
                            Double.parseDouble(data[4])
                    ));
                } else {
                    vehicles.add(new Van(
                            data[0],
                            Double.parseDouble(data[2]),
                            Double.parseDouble(data[3]),
                            Double.parseDouble(data[4])
                    ));
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error reading fleet.csv: " + e.getMessage());
        }

        // ---------- PRINT VEHICLE DETAILS ----------
        System.out.println("\n----- VEHICLE DETAILS -----");
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);

            System.out.println(
                    "Vehicle ID: " + v.getId() +
                    ", Capacity: " + v.getCapacity() +
                    ", Mileage: " + v.getMileage() +
                    ", Rate: " + v.getRate() +
                    ", Type: " + v.getClass().getSimpleName()
            );
        }

        // ---------- COST CALCULATION ----------
        RoutePlanner planner = PlannerFactory.getPlanner();

        PriorityQueue<Map.Entry<Routes, Double>> pq =
                new PriorityQueue<>(Map.Entry.comparingByValue());

        try {
        	for (int i = 0; i < routes.size(); i++) {
        	    Routes route = routes.get(i);

        	    for (int j = 0; j < vehicles.size(); j++) {
        	        Vehicle vehicle = vehicles.get(j);

        	        if (route.getLoad() > vehicle.getCapacity()) {
        	            throw new OverCapcityException(
        	                "Load exceeds vehicle capacity for route " + route.getRouteId()
        	            );
        	        }

        	        double cost = planner.calculateCost(route, vehicle);
        	        pq.add(new AbstractMap.SimpleEntry<>(route, cost));
        	    }
        	}
            try (FileWriter fw = new FileWriter("plan.txt")) {

                Map.Entry<Routes, Double> best = pq.poll();

                fw.write("Best Route: " + best.getKey().getRouteId() +
                        "\nMinimum Cost: " + best.getValue());
                System.out.println("=================================");
                System.out.println("\nPlan generated successfully!");
                System.out.println("Best Route: " + best.getKey().getRouteId());
                System.out.println("Minimum Cost: " + best.getValue());
            }

        } catch (OverCapcityException | IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
