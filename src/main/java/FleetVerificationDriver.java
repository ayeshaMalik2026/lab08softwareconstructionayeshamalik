import java.util.List;

public class FleetVerificationDriver {

    public static void main(String[] args) {
        runTestCaseA();
        System.out.println();
        runTestCaseB();
    }

    private static void runTestCaseA() {
        System.out.println("=== TEST CASE A: Aggregation Lifecycle Independence ===");

        Driver d1 = new Driver("DRV-101", "Bilal Ahmad", "LIC-ABT-8841");
        Driver d2 = new Driver("DRV-102", "Sana Tariq", "LIC-ABT-9920");

        Vehicle v1 = new Vehicle("VIN-001", "FleetVan X1", "ENG-9001", 2200, "Diesel");
        Vehicle v2 = new Vehicle("VIN-002", "CargoTruck T4", "ENG-9002", 4500, "Diesel");

        v1.assignDriver(d1);
        v2.assignDriver(d2);

        FleetDepot depot = new FleetDepot("DEP-01", "Abbottabad Hub");
        depot.assignVehicle(v1);
        depot.assignVehicle(v2);

        System.out.println("Before depot nullification: " + depot.getAssignedVehicles().size() + " vehicles assigned.");

        // Explicitly nullify the depot reference
        depot = null;

        System.out.println("Depot reference set to: " + depot);
        System.out.println("Vehicle 1 still active in heap: " + v1);
        System.out.println("Vehicle 2 still active in heap: " + v2);
        System.out.println("Driver 1 still active in heap: " + d1);
        System.out.println("Driver 2 still active in heap: " + d2);
    }

    private static void runTestCaseB() {
        System.out.println("=== TEST CASE B: Composition Lifetime Binding & Encapsulation ===");

        Vehicle truck = new Vehicle("VIN-777", "Hauler Pro", "ENG-7770", 3000, "Diesel");
        truck.addMaintenanceRecord("LOG-01", "Oil and filter change", 145.00);
        truck.addMaintenanceRecord("LOG-02", "Brake pad inspection", 210.50);

        Engine leakedEngine = truck.getEngine();
        System.out.println("Returned copy hashCode: " + System.identityHashCode(leakedEngine));
        System.out.println("LeakedEngine before mutation: " + leakedEngine);

        // Attempt to mutate leakedEngine
        leakedEngine.setEngineNumber("HACKED-ENGINE-999");
        leakedEngine.setDisplacementCC(9999);
        leakedEngine.setFuelType("Water");

        System.out.println("LeakedEngine after mutation:  " + leakedEngine);
        System.out.println("Actual Vehicle engine (via fresh getEngine()): " + truck.getEngine());

        // Inspect maintenance history and attempt mutation
        List<MaintenanceLog> historyCopy = truck.getMaintenanceHistory();
        System.out.println("Maintenance history count before mutation attempt: " + historyCopy.size());

        try {
            historyCopy.clear();
            System.out.println("ERROR: historyCopy.clear() succeeded unexpectedly.");
        } catch (UnsupportedOperationException ex) {
            System.out.println("Blocked list clear() on unmodifiable history view: " + ex.getClass().getSimpleName());
        }

        // Even if a log element inside a mutable copy were modified, internal records stay safe
        if (!historyCopy.isEmpty()) {
            historyCopy.get(0).setServiceCost(0.0);
        }

        System.out.println("Actual Vehicle maintenance history after mutation attempts:");
        for (MaintenanceLog log : truck.getMaintenanceHistory()) {
            System.out.println("  - " + log);
        }
    }
}