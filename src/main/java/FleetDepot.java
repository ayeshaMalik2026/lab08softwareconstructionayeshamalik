import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FleetDepot {
    private String depotId;
    private String locationName;
    private final List<Vehicle> assignedVehicles;

    public FleetDepot(String depotId, String locationName) {
        if (depotId == null || depotId.isBlank()) {
            throw new IllegalArgumentException("depotId must not be null or blank.");
        }
        if (locationName == null || locationName.isBlank()) {
            throw new IllegalArgumentException("locationName must not be null or blank.");
        }
        this.depotId = depotId.trim();
        this.locationName = locationName.trim();
        this.assignedVehicles = new ArrayList<>();
    }

    public String getDepotId() {
        return depotId;
    }

    public void setDepotId(String depotId) {
        if (depotId == null || depotId.isBlank()) {
            throw new IllegalArgumentException("depotId must not be null or blank.");
        }
        this.depotId = depotId.trim();
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        if (locationName == null || locationName.isBlank()) {
            throw new IllegalArgumentException("locationName must not be null or blank.");
        }
        this.locationName = locationName.trim();
    }

    public void assignVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Cannot assign a null vehicle.");
        }
        if (!assignedVehicles.contains(vehicle)) {
            assignedVehicles.add(vehicle);
        }
    }

    public boolean releaseVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return false;
        }
        return assignedVehicles.remove(vehicle);
    }

    public List<Vehicle> getAssignedVehicles() {
        return Collections.unmodifiableList(assignedVehicles);
    }

    @Override
    public String toString() {
        return "FleetDepot{depotId='" + depotId + "', location='" + locationName
                + "', vehicleCount=" + assignedVehicles.size() + "}";
    }

    
}