import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class VehicleRentalService {

    private VehicleDAO vehicleDAO = new VehicleDAO();
    private RentalDAO rentalDAO = new RentalDAO();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- Vehicle Rental System ---");
            System.out.println("1. Show All Vehicles");
            System.out.println("2. Rent a Vehicle");
            System.out.println("3. Show All Rentals");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1 -> showAllVehicles();
                    case 2 -> rentVehicle();
                    case 3 -> showAllRentals();
                    case 4 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private void showAllVehicles() throws SQLException {
        List<Vehicle> vehicles = vehicleDAO.getAllVehicles();
        System.out.println("\nAvailable Vehicles:");
        for (Vehicle v : vehicles) {
            System.out.println(v.getVehicleId() + ". " + v.getModel() + " (" + v.getType() + ") - Available: " + v.isAvailable());
        }
    }

    private void rentVehicle() throws SQLException {
        System.out.print("Enter Vehicle ID to rent: ");
        int vehicleId = scanner.nextInt();
        scanner.nextLine();

        Vehicle vehicle = vehicleDAO.getVehicleById(vehicleId);
        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        if (!vehicle.isAvailable()) {
            System.out.println("Sorry, this vehicle is currently not available.");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter Rent Date (yyyy-mm-dd): ");
        String rentDateStr = scanner.nextLine();
        System.out.print("Enter Return Date (yyyy-mm-dd): ");
        String returnDateStr = scanner.nextLine();

        Date rentDate = Date.valueOf(rentDateStr);
        Date returnDate = Date.valueOf(returnDateStr);

        Rental rental = new Rental(vehicleId, customerName, rentDate, returnDate);
        rentalDAO.rentVehicle(rental);
        vehicleDAO.updateAvailability(vehicleId, false);

        System.out.println("Vehicle rented successfully!");
    }

    private void showAllRentals() throws SQLException {
        List<Rental> rentals = rentalDAO.getAllRentals();
        System.out.println("\nAll Rentals:");
        for (Rental r : rentals) {
            System.out.println("Rental ID: " + r.getRentalId() + ", Vehicle ID: " + r.getVehicleId() + ", Customer: " + r.getCustomerName() +
                    ", From: " + r.getRentDate() + ", To: " + r.getReturnDate());
        }
    }
}
