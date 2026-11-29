package SEAN_2412489.nonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class MaintenanceHistoryRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String recordId;
    private String ferryId;
    private String component;
    private String type;
    private LocalDate date;
    private double cost;
    private String status;
    private String workDescription;
    private String sparePartsUsed;
    private double repairTimeHours;
    private String remarks;

    public MaintenanceHistoryRecord(String recordId, String ferryId, String component, String type,
                                    LocalDate date, double cost, String status,
                                    String workDescription, String sparePartsUsed,
                                    double repairTimeHours, String remarks) {
        this.recordId = recordId;
        this.ferryId = ferryId;
        this.component = component;
        this.type = type;
        this.date = date;
        this.cost = cost;
        this.status = status;
        this.workDescription = workDescription;
        this.sparePartsUsed = sparePartsUsed;
        this.repairTimeHours = repairTimeHours;
        this.remarks = remarks;
    }

    public String getRecordId() { return recordId; }
    public String getFerryId() { return ferryId; }
    public String getComponent() { return component; }
    public String getType() { return type; }
    public LocalDate getDate() { return date; }
    public double getCost() { return cost; }
    public String getStatus() { return status; }
    public String getWorkDescription() { return workDescription; }
    public String getSparePartsUsed() { return sparePartsUsed; }
    public double getRepairTimeHours() { return repairTimeHours; }
    public String getRemarks() { return remarks; }
}
