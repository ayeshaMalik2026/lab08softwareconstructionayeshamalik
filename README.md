# Lab Task 08: Object-Oriented Programming (OOP) in Java — FleetOps

## Overview
Implements the core domain classes for the **FleetOps** vehicle and fleet management system in Java using Apache NetBeans:
- **Aggregation:** `Driver` and `FleetDepot` manage independent lifecycles and shared references.
- **Composition & Representation Exposure Prevention:** `Vehicle` owns `Engine` and `MaintenanceLog` entries internally and uses copy constructors plus unmodifiable views to prevent external mutation.
- **Verification Driver:** `FleetVerificationDriver` executes test cases verifying aggregation lifecycle independence and composition encapsulation.

## Project Structure
- `src/main/java/Driver.java`
- `src/main/java/FleetDepot.java`
- `src/main/java/Engine.java`
- `src/main/java/MaintenanceLog.java`
- `src/main/java/Vehicle.java`
- `src/main/java/FleetVerificationDriver.java`

## How to Run
1. Open the project (`Lab04_ObjectRelationships_Student`) in **Apache NetBeans**.
2. Right-click `FleetVerificationDriver.java` and select **Run File** (or press **Shift + F6**).
