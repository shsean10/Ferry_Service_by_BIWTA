package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class DredgingBudget implements Serializable {
    private String budgetId;
    private String riverChannel;
    private double allocatedAmount;
    private LocalDate allocationDate;
    private String status;

    public DredgingBudget(String budgetId, String riverChannel, double allocatedAmount,
                          LocalDate allocationDate, String status) {
        this.budgetId = budgetId;
        this.riverChannel = riverChannel;
        this.allocatedAmount = allocatedAmount;
        this.allocationDate = allocationDate;
        this.status = status;
    }

    public String getBudgetId() { return budgetId; }
    public void setBudgetId(String budgetId) { this.budgetId = budgetId; }

    public String getRiverChannel() { return riverChannel; }
    public void setRiverChannel(String riverChannel) { this.riverChannel = riverChannel; }

    public double getAllocatedAmount() { return allocatedAmount; }
    public void setAllocatedAmount(double allocatedAmount) { this.allocatedAmount = allocatedAmount; }

    public LocalDate getAllocationDate() { return allocationDate; }
    public void setAllocationDate(LocalDate allocationDate) { this.allocationDate = allocationDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}