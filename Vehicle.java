public class Vehicle {
    private int vehicleId;
    private String model;
    private String type;
    private boolean available;

    public Vehicle(int vehicleId, String model, String type, boolean available) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.type = type;
        this.available = available;
    }

    public int getVehicleId() { return vehicleId; }
    public String getModel() { return model; }
    public String getType() { return type; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
