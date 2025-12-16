package Model;

public class Truck extends Vehicle{
    public Truck(String id, double mileage, double rate, double capacity) {
        super(id, mileage, rate, capacity);
    }

    public String getType() {
        return "Truck";
    }
}
