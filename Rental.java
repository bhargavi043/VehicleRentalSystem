import java.sql.Date;

public class Rental {
    private int rentalId;
    private int vehicleId;
    private String customerName;
    private Date rentDate;
    private Date returnDate;

    public Rental(int rentalId, int vehicleId, String customerName, Date rentDate, Date returnDate) {
        this.rentalId = rentalId;
        this.vehicleId = vehicleId;
        this.customerName = customerName;
        this.rentDate = rentDate;
        this.returnDate = returnDate;
    }

    public Rental(int vehicleId, String customerName, Date rentDate, Date returnDate) {
        this.vehicleId = vehicleId;
        this.customerName = customerName;
        this.rentDate = rentDate;
        this.returnDate = returnDate;
    }

    public int getRentalId() { return rentalId; }
    public int getVehicleId() { return vehicleId; }
    public String getCustomerName() { return customerName; }
    public Date getRentDate() { return rentDate; }
    public Date getReturnDate() { return returnDate; }
}
