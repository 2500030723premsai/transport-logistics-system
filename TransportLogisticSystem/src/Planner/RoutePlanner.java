package Planner;
import Model.Routes;

import Model.Vehicle;

public interface RoutePlanner{
	
    double calculateCost(Routes route, Vehicle vehicle);

}

