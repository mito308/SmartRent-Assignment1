public class Main {
    public static void main(String[] args) {
        RentalService service = new RentalService("SmartRent");
        Client client = new Client("Meirzhan", 1);
        Vehicle car1 = new Vehicle("Toyota Camry", 15000);
        Vehicle car2 = new Vehicle("Hyundai Elantra", 12000);

        service.printInfo();
        client.printInfo();
        car1.printInfo();
        car2.printInfo();

        // Compare the two vehicles by daily price.
        if (car1.getPricePerDay() < car2.getPricePerDay()) {
            System.out.println(car1.getModel() + " is cheaper.");
        } else if (car1.getPricePerDay() > car2.getPricePerDay()) {
            System.out.println(car2.getModel() + " is cheaper.");
        } else {
            System.out.println("Both vehicles cost the same per day.");
        }

        // Rent the second car and try to rent it again.
        service.rentVehicle(client, car2, 3);
        car2.printInfo();
        service.rentVehicle(client, car2, 2);
    }
}
