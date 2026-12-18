public class Vehicle {
    private String model;
    private int pricePerDay; // KZT
    private boolean available;

    public Vehicle(String model, int pricePerDay) {
        this.model = model;
        setPricePerDay(pricePerDay);
        this.available = true;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(int pricePerDay) {
        if (pricePerDay <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.pricePerDay = pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void printInfo() {
        System.out.println(model + " | " + pricePerDay + " KZT/day | Available: " + available);
    }
}
