package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class RevenueRecord implements Serializable {
    private String recordId;
    private String routeName;
    private int ticketsSold;
    private double totalRevenue;
    private LocalDate recordDate;

    public RevenueRecord(String recordId, String routeName, int ticketsSold,
                         double totalRevenue, LocalDate recordDate) {
        this.recordId = recordId;
        this.routeName = routeName;
        this.ticketsSold = ticketsSold;
        this.totalRevenue = totalRevenue;
        this.recordDate = recordDate;
    }

    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }

    public String getRouteName() { return routeName; }
    public void setRouteName(String routeName) { this.routeName = routeName; }

    public int getTicketsSold() { return ticketsSold; }
    public void setTicketsSold(int ticketsSold) { this.ticketsSold = ticketsSold; }

    public double getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }

    public LocalDate getRecordDate() { return recordDate; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }
}