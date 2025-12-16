package Model;

public  abstract class Vehicle {
// encapsulation 
    protected String id;
    protected double mileage;
    protected double rate;
    protected double capacity;

    public Vehicle(String id, double mileage, double rate, double capacity) {
        this.id = id;
        this.mileage = mileage;
        this.rate = rate;
        this.capacity = capacity;
    }
    public String getId() {
		return "Id";
    	
    }

    public double getMileage() {
        return mileage;
    }

    public double getRate() {
        return rate;
    }

    public double getCapacity() {
        return capacity;
    }

    public abstract String getType();
}

