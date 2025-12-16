package App;
import Model.*;
import Planner.*;
import Exception.*;

import java.io.*;
import java.util.*;

public class Mainapp1 {

    public static void main(String[] args) {

        List<Routes> routes = new ArrayList<>();
        List<Vehicle> vehicles = new ArrayList<>();
        try {
            Scanner sc = new Scanner(new File("C:\\Users\\pream\\OneDrive\\Desktop\\routes.csv"));
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                String routeId = data[0];
                double distance = Double.parseDouble(data[1]);
                double load = Double.parseDouble(data[2]);

                routes.add(new Routes(routeId, distance, load));
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error reading routes.csv: " + e.getMessage());
        }

        // ---------- READ fleet.csv ----------
        try {
            Scanner sc = new Scanner(new File("C:\\Users\\pream\\OneDrive\\Desktop\\fleet.csv"));
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                String id = data[0];
                String type = data[1];
                double mileage = Double.parseDouble(data[2]);
                double rate = Double.parseDouble(data[3]);
                double capacity = Double.parseDouble(data[4]);

                if (type.equalsIgnoreCase("Truck")) {
                    vehicles.add(new Truck(id, mileage, rate, capacity));
                } else {
                    vehicles.add(new Van(id, mileage, rate, capacity));
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading fleet.csv: " + e.getMessage());
        }
        RoutePlanner planner = PlannerFactory.getPlanner();

        double minCost = Double.MAX_VALUE;
        String bestRoute = "";

        try {
            for (Routes route : routes) {
                for (Vehicle vehicle : vehicles) {
                    if (route.getLoad() > vehicle.getCapacity()) {
                        continue;
                    }

                    double cost = planner.calculateCost(route, vehicle);

                    if (cost < minCost) {
                        minCost = cost;
                        bestRoute = route.getRouteId();
                    }
                }
            }
            try (FileWriter fw = new FileWriter("plan.txt")) {
                fw.write("Best Route: " + bestRoute + "\n");
                fw.write("Minimum Cost: " + minCost);
            }

            System.out.println("Plan generated successfully!");
            System.out.println("Best Route: " + bestRoute);
            System.out.println("Minimum Cost: " + minCost);

        } catch (Exception e) {
            System.out.println("Error during planning: " + e.getMessage());
        }
    }
}
