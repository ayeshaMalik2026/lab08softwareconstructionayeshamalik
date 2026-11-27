public class Engine {
    private String engineNumber;
    private int displacementCC;
    private String fuelType;

    public Engine(String engineNumber, int displacementCC, String fuelType) {
        if (engineNumber == null || engineNumber.isBlank()) {
            throw new IllegalArgumentException("engineNumber must not be null or blank.");
        }
        if (displacementCC <= 0) {
            throw new IllegalArgumentException("displacementCC must be positive.");
        }
        if (fuelType == null || fuelType.isBlank()) {
            throw new IllegalArgumentException("fuelType must not be null or blank.");
        }
        this.engineNumber = engineNumber.trim();
        this.displacementCC = displacementCC;
        this.fuelType = fuelType.trim();
    }

    // Copy constructor for defensive cloning
    public Engine(Engine other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot copy a null Engine.");
        }
        this.engineNumber = other.engineNumber;
        this.displacementCC = other.displacementCC;
        this.fuelType = other.fuelType;
    }

    public String getEngineNumber() {
        return engineNumber;
    }

    public void setEngineNumber(String engineNumber) {
        if (engineNumber == null || engineNumber.isBlank()) {
            throw new IllegalArgumentException("engineNumber must not be null or blank.");
        }
        this.engineNumber = engineNumber.trim();
    }

    public int getDisplacementCC() {
        return displacementCC;
    }

    public void setDisplacementCC(int displacementCC) {
        if (displacementCC <= 0) {
            throw new IllegalArgumentException("displacementCC must be positive.");
        }
        this.displacementCC = displacementCC;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        if (fuelType == null || fuelType.isBlank()) {
            throw new IllegalArgumentException("fuelType must not be null or blank.");
        }
        this.fuelType = fuelType.trim();
    }

    @Override
    public String toString() {
        return "Engine{number='" + engineNumber + "', cc=" + displacementCC + ", fuel='" + fuelType + "'}";
    }
}