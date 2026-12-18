public class RentalService {
    private String companyName;

    public RentalService(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void printInfo() {
        System.out.println("Rental service: " + companyName);
    }

    public void rentVehicle(Client client, Vehicle vehicle, int days) {
        if (days <= 0) {
            System.out.println("Enter a positive number of days.");
            return;
        }
        if (!vehicle.isAvailable()) {
            System.out.println(vehicle.getModel() + " is already rented.");
            return;
        }

        long total = (long) vehicle.getPricePerDay() * days;
        vehicle.setAvailable(false);
        System.out.println(client.getName() + " rented " + vehicle.getModel()
                + " for " + days + " days. Total: " + total + " KZT");
    }
}
