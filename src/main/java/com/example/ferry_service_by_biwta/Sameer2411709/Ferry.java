package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class Ferry implements Serializable {
    private String ferryId;
    private int maxPassengerCapacity;
    private int maxVehicleCapacity;
    private double maxWeightTons;
    private String vesselClass;
    private String status;
    private LocalDate certificateExpiry;
    private LocalDate lastMaintenanceDate;

    public Ferry(String ferryId, int maxPassengerCapacity, int maxVehicleCapacity, double maxWeightTons,
                 String vesselClass, String status, LocalDate certificateExpiry, LocalDate lastMaintenanceDate) {
        this.ferryId = ferryId;
        this.maxPassengerCapacity = maxPassengerCapacity;
        this.maxVehicleCapacity = maxVehicleCapacity;
        this.maxWeightTons = maxWeightTons;
        this.vesselClass = vesselClass;
        this.status = status;
        this.certificateExpiry = certificateExpiry;
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    public boolean isFitForService() {
        return "Active".equalsIgnoreCase(status)
                && certificateExpiry != null
                && !certificateExpiry.isBefore(LocalDate.now());
    }

    public boolean checkCapacity(int pax, double weight) {
        return pax <= maxPassengerCapacity && weight <= maxWeightTons;
    }

    public String getFerryId() { return ferryId; }
    public void setFerryId(String ferryId) { this.ferryId = ferryId; }

    public int getMaxPassengerCapacity() { return maxPassengerCapacity; }
    public void setMaxPassengerCapacity(int maxPassengerCapacity) { this.maxPassengerCapacity = maxPassengerCapacity; }

    public int getMaxVehicleCapacity() { return maxVehicleCapacity; }
    public void setMaxVehicleCapacity(int maxVehicleCapacity) { this.maxVehicleCapacity = maxVehicleCapacity; }

    public double getMaxWeightTons() { return maxWeightTons; }
    public void setMaxWeightTons(double maxWeightTons) { this.maxWeightTons = maxWeightTons; }

    public String getVesselClass() { return vesselClass; }
    public void setVesselClass(String vesselClass) { this.vesselClass = vesselClass; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getCertificateExpiry() { return certificateExpiry; }
    public void setCertificateExpiry(LocalDate certificateExpiry) { this.certificateExpiry = certificateExpiry; }

    public LocalDate getLastMaintenanceDate() { return lastMaintenanceDate; }
    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) { this.lastMaintenanceDate = lastMaintenanceDate; }
}