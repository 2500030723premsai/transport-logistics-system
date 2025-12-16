package Model;

public class Van extends Vehicle {
	
	
	public Van(String id, double mileage, double rate, double capacity) {
        super(id, mileage, rate, capacity);
    }

	public String getType() {
		return "Van";
	}

}
