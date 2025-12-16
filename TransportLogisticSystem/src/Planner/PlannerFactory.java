package Planner;

public class PlannerFactory {
	   public static RoutePlanner getPlanner() {
		   
	        return  new SimpleCostPlanner();
	    }
	   
}

