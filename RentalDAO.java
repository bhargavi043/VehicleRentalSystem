import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalDAO {

    public void rentVehicle(Rental rental) throws SQLException {
        String sql = "INSERT INTO rentals (vehicle_id, customer_name, rent_date, return_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, rental.getVehicleId());
            ps.setString(2, rental.getCustomerName());
            ps.setDate(3, rental.getRentDate());
            ps.setDate(4, rental.getReturnDate());
            ps.executeUpdate();
        }
    }

    public List<Rental> getAllRentals() throws SQLException {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT * FROM rentals";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rentals.add(new Rental(
                    rs.getInt("rental_id"),
                    rs.getInt("vehicle_id"),
                    rs.getString("customer_name"),
                    rs.getDate("rent_date"),
                    rs.getDate("return_date")
                ));
            }
        }
        return rentals;
    }
}
