package SEAN_2412489.nonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class FerryRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String ferryId;
    private String name;
    private String vesselClass;
    private String status;
    private String activeDefects;
    private double tankCapacity;
    private double fuelLevelPercent;
    private double oilLevelPercent;
    private LocalDate certificateExpiry;
    private LocalDate commissioningDate;
    private String statusHistory;
    private String defectRepairSummary;

    public FerryRecord(String ferryId, String name, String vesselClass, String status, String activeDefects,
                       double tankCapacity, double fuelLevelPercent, double oilLevelPercent,
                       LocalDate certificateExpiry, LocalDate commissioningDate,
                       String statusHistory, String defectRepairSummary) {
        this.ferryId = ferryId;
        this.name = name;
        this.vesselClass = vesselClass;
        this.status = status;
        this.activeDefects = activeDefects;
        this.tankCapacity = tankCapacity;
        this.fuelLevelPercent = fuelLevelPercent;
        this.oilLevelPercent = oilLevelPercent;
        this.certificateExpiry = certificateExpiry;
        this.commissioningDate = commissioningDate;
        this.statusHistory = statusHistory;
        this.defectRepairSummary = defectRepairSummary;
    }

    public String getFerryId() { return ferryId; }
    public String getName() { return name; }
    public String getVesselClass() { return vesselClass; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getActiveDefects() { return activeDefects; }
    public void setActiveDefects(String activeDefects) { this.activeDefects = activeDefects; }
    public double getTankCapacity() { return tankCapacity; }
    public double getFuelLevelPercent() { return fuelLevelPercent; }
    public void setFuelLevelPercent(double fuelLevelPercent) { this.fuelLevelPercent = fuelLevelPercent; }
    public double getOilLevelPercent() { return oilLevelPercent; }
    public void setOilLevelPercent(double oilLevelPercent) { this.oilLevelPercent = oilLevelPercent; }
    public LocalDate getCertificateExpiry() { return certificateExpiry; }
    public LocalDate getCommissioningDate() { return commissioningDate; }
    public String getStatusHistory() { return statusHistory; }
    public void appendStatusHistory(String entry) {
        this.statusHistory = (this.statusHistory == null || this.statusHistory.isEmpty())
                ? entry : this.statusHistory + "\n" + entry;
    }
    public String getDefectRepairSummary() { return defectRepairSummary; }
}
