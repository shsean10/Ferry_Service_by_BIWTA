package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class TariffMatrix implements Serializable {
    private String routeName;
    private String passengerClass;
    private double ticketFare;
    private LocalDate effectiveDate;

    public TariffMatrix(String routeName, String passengerClass, double ticketFare, LocalDate effectiveDate) {
        this.routeName = routeName;
        this.passengerClass = passengerClass;
        this.ticketFare = ticketFare;
        this.effectiveDate = effectiveDate;
    }

    public String getRouteName() { return routeName; }
    public void setRouteName(String routeName) { this.routeName = routeName; }

    public String getPassengerClass() { return passengerClass; }
    public void setPassengerClass(String passengerClass) { this.passengerClass = passengerClass; }

    public double getTicketFare() { return ticketFare; }
    public void setTicketFare(double ticketFare) { this.ticketFare = ticketFare; }

    public LocalDate getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDate effectiveDate) { this.effectiveDate = effectiveDate; }
}