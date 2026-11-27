

import java.util.Objects;

public class Driver {
    private String driverId;
    private String fullName;
    private String licenseNumber;

    public Driver(String driverId, String fullName, String licenseNumber) {
        this.driverId = validateNonBlank(driverId, "driverId");
        this.fullName = validateNonBlank(fullName, "fullName");
        this.licenseNumber = validateNonBlank(licenseNumber, "licenseNumber");
    }

    private String validateNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank.");
        }
        return value.trim();
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = validateNonBlank(driverId, "driverId");
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = validateNonBlank(fullName, "fullName");
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = validateNonBlank(licenseNumber, "licenseNumber");
    }

    @Override
    public String toString() {
        return "Driver{id='" + driverId + "', name='" + fullName + "', license='" + licenseNumber + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Driver driver)) return false;
        return Objects.equals(driverId, driver.driverId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(driverId);
    }
}