package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class SupplyDrop implements Serializable {
    private String dropId;
    private String missionId;
    private String supplyType;
    private int quantity;
    private LocalDate dropDate;

    public SupplyDrop(String dropId, String missionId, String supplyType,
                      int quantity, LocalDate dropDate) {
        this.dropId = dropId;
        this.missionId = missionId;
        this.supplyType = supplyType;
        this.quantity = quantity;
        this.dropDate = dropDate;
    }

    public String getDropId() { return dropId; }
    public void setDropId(String dropId) { this.dropId = dropId; }

    public String getMissionId() { return missionId; }
    public void setMissionId(String missionId) { this.missionId = missionId; }

    public String getSupplyType() { return supplyType; }
    public void setSupplyType(String supplyType) { this.supplyType = supplyType; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public LocalDate getDropDate() { return dropDate; }
    public void setDropDate(LocalDate dropDate) { this.dropDate = dropDate; }
}