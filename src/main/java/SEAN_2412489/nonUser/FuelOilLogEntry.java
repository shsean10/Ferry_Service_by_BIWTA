package SEAN_2412489.nonUser;

import java.io.Serializable;

public class FuelOilLogEntry implements Serializable {
    private static final long serialVersionUID = 1L;

    private String logId;
    private String ferryId;
    private String entryType;
    private String refillDate;
    private double quantityLitres;
    private double tankPercent;

    public FuelOilLogEntry(String logId, String ferryId, String entryType, String refillDate,
                           double quantityLitres, double tankPercent) {
        this.logId = logId;
        this.ferryId = ferryId;
        this.entryType = entryType;
        this.refillDate = refillDate;
        this.quantityLitres = quantityLitres;
        this.tankPercent = tankPercent;
    }

    public String getLogId() { return logId; }
    public String getFerryId() { return ferryId; }
    public String getEntryType() { return entryType; }
    public String getRefillDate() { return refillDate; }
    public double getQuantityLitres() { return quantityLitres; }
    public double getTankPercent() { return tankPercent; }
}
