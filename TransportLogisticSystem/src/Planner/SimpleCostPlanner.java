package Planner;

import Model.Routes;
import Model.Vehicle;

public class SimpleCostPlanner implements RoutePlanner {

	
	public double calculateCost(Routes route, Vehicle vehicle) {

		return  (route.getDistance() * vehicle.getRate())/ vehicle.getMileage();
	}



}
