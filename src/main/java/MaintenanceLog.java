public class MaintenanceLog {
    private String logId;
    private String serviceDescription;
    private double serviceCost;

    public MaintenanceLog(String logId, String serviceDescription, double serviceCost) {
        if (logId == null || logId.isBlank()) {
            throw new IllegalArgumentException("logId must not be null or blank.");
        }
        if (serviceDescription == null || serviceDescription.isBlank()) {
            throw new IllegalArgumentException("serviceDescription must not be null or blank.");
        }
        if (serviceCost < 0) {
            throw new IllegalArgumentException("serviceCost cannot be negative.");
        }
        this.logId = logId.trim();
        this.serviceDescription = serviceDescription.trim();
        this.serviceCost = serviceCost;
    }

    // Copy constructor for defensive duplication
    public MaintenanceLog(MaintenanceLog other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot copy a null MaintenanceLog.");
        }
        this.logId = other.logId;
        this.serviceDescription = other.serviceDescription;
        this.serviceCost = other.serviceCost;
    }

    public String getLogId() {
        return logId;
    }

    public void setLogId(String logId) {
        if (logId == null || logId.isBlank()) {
            throw new IllegalArgumentException("logId must not be null or blank.");
        }
        this.logId = logId.trim();
    }

    public String getServiceDescription() {
        return serviceDescription;
    }

    public void setServiceDescription(String serviceDescription) {
        if (serviceDescription == null || serviceDescription.isBlank()) {
            throw new IllegalArgumentException("serviceDescription must not be null or blank.");
        }
        this.serviceDescription = serviceDescription.trim();
    }

    public double getServiceCost() {
        return serviceCost;
    }

    public void setServiceCost(double serviceCost) {
        if (serviceCost < 0) {
            throw new IllegalArgumentException("serviceCost cannot be negative.");
        }
        this.serviceCost = serviceCost;
    }

    @Override
    public String toString() {
        return "MaintenanceLog{id='" + logId + "', desc='" + serviceDescription
                + "', cost=" + String.format("%.2f", serviceCost) + "}";
    }
}